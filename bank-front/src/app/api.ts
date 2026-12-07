export const API = 'http://localhost:9090';

export function errorMessage(e: any): string {
  if (typeof e.error === 'string' && e.error) return e.error;
  return e.error?.message || e.message || 'Erreur';
}
