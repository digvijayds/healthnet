import React from 'react';
import { Outlet } from 'react-router-dom';
import Sidebar from './Sidebar.jsx';
import { Bell, Search } from 'lucide-react';

export default function DashboardLayout() {
  return (
    <div className="min-h-screen bg-surface-50 flex">
      {/* Sidebar - fixed width for desktop */}
      <Sidebar />
      
      <div className="flex-1 flex flex-col min-w-0">
        {/* Top Navigation / Header */}
        <header className="h-16 bg-white/80 backdrop-blur-md border-b border-surface-200 flex items-center justify-between px-8 sticky top-0 z-10">
          <div className="flex flex-1 items-center gap-4">
            <div className="relative w-full max-w-md hidden md:block">
              <Search className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-surface-400" />
              <input 
                type="text" 
                placeholder="Search citizens, cases, or programs..." 
                className="w-full pl-10 pr-4 py-2 bg-surface-100 border-none rounded-lg text-sm focus:ring-2 focus:ring-brand-500/20 focus:bg-white transition-all"
              />
            </div>
          </div>
          <div className="flex items-center gap-5 pl-4">
            <button className="relative p-2 text-surface-400 hover:text-brand-600 transition-colors rounded-full hover:bg-surface-100">
              <Bell className="w-5 h-5" />
              <span className="absolute top-1.5 right-1.5 w-2 h-2 bg-rose-500 rounded-full border-2 border-white"></span>
            </button>
          </div>
        </header>

        {/* Main Content Area */}
        <main className="flex-1 p-8 overflow-y-auto">
          <div className="max-w-7xl mx-auto animate-in fade-in duration-500">
            <Outlet />
          </div>
        </main>
      </div>
    </div>
  );
}
