import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';

import { API_URL } from './api.config';
import { AuthService } from './auth.service';

export const authInterceptor: HttpInterceptorFn = (request, next) => {
  const authService = inject(AuthService);
  const token = authService.token;

  const esPeticionApi = request.url.startsWith(API_URL);
  const esPeticionAuth = request.url.startsWith(`${API_URL}/auth/`);

  if (!token || !esPeticionApi || esPeticionAuth) {
    return next(request);
  }

  return next(
    request.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`,
      },
    }),
  );
};