import { HttpErrorResponse } from '@angular/common/http';

export function getFriendlyHttpErrorMessage(error: unknown, fallbackMessage: string): string {
  if (!(error instanceof HttpErrorResponse)) {
    return fallbackMessage;
  }

  const backendMessage = extractBackendMessage(error.error);

  if (backendMessage) {
    return backendMessage;
  }

  if (error.status === 0) {
    return 'The server could not be reached. Check your connection and try again.';
  }

  if (error.status === 400) {
    return 'The request could not be completed. Please review your input and try again.';
  }

  if (error.status === 401 || error.status === 403) {
    return 'You do not have permission to perform this action.';
  }

  if (error.status === 404) {
    return 'The requested item could not be found.';
  }

  if (error.status === 409) {
    return 'This item is already in use or cannot be changed right now.';
  }

  if (error.status >= 500) {
    return 'The server encountered a problem. Please try again later.';
  }

  return fallbackMessage;
}

function extractBackendMessage(body: unknown): string | null {
  if (typeof body === 'string') {
    const trimmed = body.trim();

    if (trimmed.includes("Validation failed for object='orgRegistrationRequestDTO'")) {
      return null;
    }

    return trimmed.length > 0 ? trimmed : null;
  }

  if (body && typeof body === 'object' && 'message' in body) {
    const message = (body as { message?: unknown }).message;

    if (typeof message === 'string') {
      const trimmed = message.trim();

      return trimmed.length > 0 ? trimmed : null;
    }
  }

  return null;
}
