import React from 'react';
import { cn } from './Button';

export function Table({ className, ...props }) {
  return (
    <div className="w-full overflow-auto rounded-xl border border-surface-200 bg-white shadow-sm">
      <table className={cn("w-full caption-bottom text-sm", className)} {...props} />
    </div>
  );
}

export function TableHeader({ className, ...props }) {
  return <thead className={cn("[&_tr]:border-b bg-surface-50/50", className)} {...props} />;
}

export function TableBody({ className, ...props }) {
  return <tbody className={cn("[&_tr:last-child]:border-0", className)} {...props} />;
}

export function TableRow({ className, ...props }) {
  return (
    <tr
      className={cn(
        "border-b border-surface-100 transition-colors hover:bg-surface-50/50 data-[state=selected]:bg-surface-100",
        className
      )}
      {...props}
    />
  );
}

export function TableHead({ className, ...props }) {
  return (
    <th
      className={cn(
        "h-12 px-4 text-left align-middle font-semibold text-surface-500 [&:has([role=checkbox])]:pr-0",
        className
      )}
      {...props}
    />
  );
}

export function TableCell({ className, ...props }) {
  return (
    <td
      className={cn("p-4 align-middle text-surface-700 [&:has([role=checkbox])]:pr-0", className)}
      {...props}
    />
  );
}
