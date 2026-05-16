import React from 'react';
import { NavLink } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext.jsx';
import {
  LayoutDashboard,
  User,
  Syringe,
  Bell,
  Stethoscope,
  PlusCircle,
  Activity,
  AlertTriangle,
  Users,
  Settings,
  FileCheck,
  FileText,
  LogOut,
  ShieldPlus,
  Heart,
  Search,
  MessageSquare,
  Lock
} from 'lucide-react';
import { cn } from '../ui/Button.jsx';

const NAV = {
  CITIZEN: [
    ['Dashboard', '/citizen', LayoutDashboard],
    ['Health Profile', '/citizen/profile', User],
    ['My Treatments', '/citizen/treatments', Heart],
    ['Notifications', '/citizen/notifications', MessageSquare],
    ['Vaccinations', '/citizen/vaccinations', Syringe],
    ['Change Password', '/change-password', Lock],
    ['Alerts', '/citizen/alerts', Bell]
  ],
  DOCTOR: [
    ['Dashboard', '/doctor', LayoutDashboard],
    ['Cases', '/doctor/cases', Stethoscope],
    ['New Case', '/doctor/cases/new', PlusCircle],
    ['Search Citizen', '/doctor/search', Search],
    ['Change Password', '/change-password', Lock]
  ],
  EPIDEMIOLOGIST: [
    ['Dashboard', '/epidemiologist', LayoutDashboard],
    ['Outbreaks', '/epidemiologist/outbreaks', Activity],
    ['Change Password', '/change-password', Lock]
  ],
  ADMIN: [
    ['Dashboard', '/admin', LayoutDashboard],
    ['Users', '/admin/users', Users],
    ['Programs', '/admin/programs', Syringe],
    ['Change Password', '/change-password', Lock]
  ],
  COMPLIANCE_OFFICER: [
    ['Dashboard', '/compliance', LayoutDashboard],
    ['Records', '/compliance/records', FileCheck],
    ['Change Password', '/change-password', Lock]
  ],
  AUDITOR: [
    ['Dashboard', '/auditor', LayoutDashboard],
    ['Reports', '/auditor/reports', FileText],
    ['Change Password', '/change-password', Lock]
  ],
};

export default function Sidebar() {
  const { user, logout } = useAuth();
  const items = NAV[user?.role] || [];

  return (
    <aside className="w-64 bg-surface-900 text-surface-50 min-h-screen flex flex-col shadow-2xl transition-all duration-300">
      <div className="h-16 flex items-center px-6 border-b border-surface-800">
        <ShieldPlus className="w-8 h-8 text-brand-500 mr-3" />
        <span className="text-xl font-display font-bold tracking-wide">HealthNet</span>
      </div>

      <div className="p-4 flex-1 overflow-y-auto">
        <nav className="space-y-1.5">
          <div className="text-xs font-semibold text-surface-500 uppercase tracking-wider mb-4 px-3 mt-4">
            Menu
          </div>
          {items.map(([label, to, Icon]) => (
            <NavLink
              key={to}
              to={to}
              end
              className={({ isActive }) => cn(
                "flex items-center gap-3 px-3 py-2.5 rounded-lg text-sm font-medium transition-all duration-200 group",
                isActive
                  ? "bg-brand-600/10 text-brand-400"
                  : "text-surface-400 hover:bg-surface-800 hover:text-surface-100"
              )}
            >
              <Icon className="w-5 h-5" />
              {label}
            </NavLink>
          ))}
        </nav>
      </div>

      <div className="p-4 border-t border-surface-800">
        <div className="flex items-center gap-3 px-3 py-3 rounded-xl bg-surface-800/50 mb-3">
          <div className="w-9 h-9 rounded-full bg-brand-600 flex items-center justify-center text-sm font-bold text-white shadow-inner">
            {user?.fullName?.charAt(0) || 'U'}
          </div>
          <div className="flex-1 min-w-0">
            <p className="text-sm font-medium text-surface-100 truncate">{user?.fullName}</p>
            <p className="text-xs text-surface-400 truncate">{user?.role?.replace('_', ' ')}</p>
          </div>
        </div>
        <button
          onClick={logout}
          className="flex items-center justify-center w-full gap-2 bg-rose-500/10 hover:bg-rose-500/20 text-rose-400 px-3 py-2 rounded-lg text-sm font-medium transition-colors"
        >
          <LogOut className="w-4 h-4" />
          Logout
        </button>
      </div>
    </aside>
  );
}
