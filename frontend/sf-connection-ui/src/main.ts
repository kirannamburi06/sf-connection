import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';

bootstrapApplication(App, appConfig).catch(() => {
  document.body.innerHTML =
    '<div style="font-family: Arial, sans-serif; padding: 24px;">' +
    '<h1 style="margin: 0 0 12px;">Application unavailable</h1>' +
    '<p style="margin: 0;">The app could not start. Please refresh the page or try again later.</p>' +
    '</div>';
});
