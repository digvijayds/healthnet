import api from './axios';
export const AuthAPI = {
  login: (data) => api.post('/auth/login', data),
  register: (data) => api.post('/auth/register', data),
};
export const CitizenAPI = {
  list: (p=0)=>api.get(`/citizens?page=${p}`),
  create: (d)=>api.post('/citizens', d),
  update: (id,d)=>api.put(`/citizens/${id}`, d),
  me: ()=>api.get('/citizens/me'),
  updateMe: (d)=>api.put('/citizens/me', d),
  get: (id)=>api.get(`/citizens/${id}`),
};
export const CaseAPI = {
  list: (p=0)=>api.get(`/cases?page=${p}`),
  listByCitizen: (citizenId, p=0)=>api.get(`/cases/citizen/${citizenId}?page=${p}`),
  create: (d)=>api.post('/cases', d),
  status: (id, body)=>api.patch(`/cases/${id}/status`, body),
  history: (id)=>api.get(`/cases/${id}/updates`),
  get: (id)=>api.get(`/cases/${id}`),
};
export const OutbreakAPI = {
  list: (p=0)=>api.get(`/outbreaks?page=${p}`),
  create: (d)=>api.post('/outbreaks', d),
  update: (id,d)=>api.put(`/outbreaks/${id}`, d),
};
export const VaccinationAPI = {
  programs: ()=>api.get('/vaccination/programs'),
  createProgram: (d)=>api.post('/vaccination/programs', d),
  immunizations: ()=>api.get('/vaccination/immunizations'),
  record: (d)=>api.post('/vaccination/immunizations', d),
};
export const ComplianceAPI = {
  list: ()=>api.get('/compliance'),
  create: (d)=>api.post('/compliance', d),
};
export const NotificationAPI = {
  mine: ()=>api.get('/notifications/me'),
  read: (id)=>api.patch(`/notifications/${id}/read`),
};
export const ReportAPI = { stats: ()=>api.get('/reports/stats') };
