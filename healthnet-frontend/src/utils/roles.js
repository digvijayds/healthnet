export const ROLES = { CITIZEN:'CITIZEN', DOCTOR:'DOCTOR', EPIDEMIOLOGIST:'EPIDEMIOLOGIST',
  ADMIN:'ADMIN', COMPLIANCE_OFFICER:'COMPLIANCE_OFFICER', AUDITOR:'AUDITOR' };
export const homeFor = (role)=>({
  CITIZEN:'/citizen', DOCTOR:'/doctor', EPIDEMIOLOGIST:'/epidemiologist',
  ADMIN:'/admin', COMPLIANCE_OFFICER:'/compliance', AUDITOR:'/auditor'
}[role] || '/');
