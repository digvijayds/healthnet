import { Routes, Route, Navigate } from 'react-router-dom';
import Login from '../pages/auth/Login.jsx';
import Register from '../pages/auth/Register.jsx';
import ChangePassword from '../pages/auth/ChangePassword.jsx';
import DashboardLayout from '../components/layout/DashboardLayout.jsx';
import PrivateRoute from './PrivateRoute.jsx';
import { useAuth } from '../context/AuthContext.jsx';
import { homeFor, ROLES } from '../utils/roles.js';

import CitizenDashboard from '../pages/citizen/Dashboard.jsx';
import CitizenProfile from '../pages/citizen/Profile.jsx';
import CitizenVaccinations from '../pages/citizen/Vaccinations.jsx';
import CitizenAlerts from '../pages/citizen/Alerts.jsx';
import ViewTreatment from '../pages/citizen/ViewTreatment.jsx';
import Notifications from '../pages/citizen/Notifications.jsx';

import DoctorDashboard from '../pages/doctor/Dashboard.jsx';
import DoctorCases from '../pages/doctor/Cases.jsx';
import DoctorNewCase from '../pages/doctor/NewCase.jsx';
import CitizenSearch from '../pages/doctor/CitizenSearch.jsx';

import EpiDashboard from '../pages/epidemiologist/Dashboard.jsx';
import EpiOutbreaks from '../pages/epidemiologist/Outbreaks.jsx';

import AdminDashboard from '../pages/admin/Dashboard.jsx';
import AdminUsers from '../pages/admin/Users.jsx';
import AdminPrograms from '../pages/admin/Programs.jsx';

import ComplianceDashboard from '../pages/compliance/Dashboard.jsx';
import ComplianceRecords from '../pages/compliance/Records.jsx';

import AuditorDashboard from '../pages/auditor/Dashboard.jsx';
import AuditorReports from '../pages/auditor/Reports.jsx';

function Root(){
  const { user } = useAuth();
  return <Navigate to={user ? homeFor(user.role) : '/login'} replace />;
}

export default function AppRoutes(){
  return (
    <Routes>
      <Route path="/" element={<Root/>}/>
      <Route path="/login" element={<Login/>}/>
      <Route path="/register" element={<Register/>}/>
      

      <Route element={<PrivateRoute roles={[ROLES.CITIZEN]}><DashboardLayout/></PrivateRoute>}>
        <Route path="/citizen" element={<CitizenDashboard/>}/>
        <Route path="/citizen/profile" element={<CitizenProfile/>}/>
        <Route path="/citizen/treatments" element={<ViewTreatment/>}/>
        <Route path="/citizen/notifications" element={<Notifications/>}/>
        <Route path="/citizen/vaccinations" element={<CitizenVaccinations/>}/>
        <Route path="/citizen/alerts" element={<CitizenAlerts/>}/>
      </Route>

      <Route element={<PrivateRoute roles={[ROLES.CITIZEN,ROLES.DOCTOR,ROLES.EPIDEMIOLOGIST,ROLES.ADMIN,ROLES.COMPLIANCE_OFFICER,ROLES.AUDITOR]}><DashboardLayout/></PrivateRoute>}>
        <Route path="/change-password" element={<ChangePassword/>}/>
      </Route>

      <Route element={<PrivateRoute roles={[ROLES.DOCTOR]}><DashboardLayout/></PrivateRoute>}>
        <Route path="/doctor" element={<DoctorDashboard/>}/>
        <Route path="/doctor/cases" element={<DoctorCases/>}/>
        <Route path="/doctor/cases/new" element={<DoctorNewCase/>}/>
        <Route path="/doctor/search" element={<CitizenSearch/>}/>
      </Route>

      <Route element={<PrivateRoute roles={[ROLES.EPIDEMIOLOGIST]}><DashboardLayout/></PrivateRoute>}>
        <Route path="/epidemiologist" element={<EpiDashboard/>}/>
        <Route path="/epidemiologist/outbreaks" element={<EpiOutbreaks/>}/>
      </Route>

      <Route element={<PrivateRoute roles={[ROLES.ADMIN]}><DashboardLayout/></PrivateRoute>}>
        <Route path="/admin" element={<AdminDashboard/>}/>
        <Route path="/admin/users" element={<AdminUsers/>}/>
        <Route path="/admin/programs" element={<AdminPrograms/>}/>
      </Route>

      <Route element={<PrivateRoute roles={[ROLES.COMPLIANCE_OFFICER]}><DashboardLayout/></PrivateRoute>}>
        <Route path="/compliance" element={<ComplianceDashboard/>}/>
        <Route path="/compliance/records" element={<ComplianceRecords/>}/>
      </Route>

      <Route element={<PrivateRoute roles={[ROLES.AUDITOR]}><DashboardLayout/></PrivateRoute>}>
        <Route path="/auditor" element={<AuditorDashboard/>}/>
        <Route path="/auditor/reports" element={<AuditorReports/>}/>
      </Route>

      <Route path="*" element={<div className="p-10">404</div>}/>
    </Routes>
  );
}
