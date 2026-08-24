import React, { useEffect, useMemo, useState } from "react";
import { createRoot } from "react-dom/client";
import {
  BrowserRouter,
  Navigate,
  Route,
  Routes,
  useLocation,
  useNavigate,
  useParams,
} from "react-router-dom";
import {
  Activity,
  AlertTriangle,
  ArrowLeft,
  BarChart3,
  Bell,
  Building2,
  Check,
  CheckCircle2,
  ChevronDown,
  ChevronRight,
  Clock3,
  Download,
  Eye,
  FileText,
  Headphones,
  LayoutDashboard,
  LifeBuoy,
  Lock,
  LogOut,
  Menu,
  MessageSquare,
  MonitorCog,
  MoreHorizontal,
  Paperclip,
  Plus,
  Search,
  Send,
  Settings,
  ShieldCheck,
  SlidersHorizontal,
  Star,
  Ticket,
  Users,
  X,
  Zap,
} from "lucide-react";
import "./styles.css";

const API = import.meta.env.VITE_API_URL || "/api";
const demoUsers = {
  customer: {
    name: "Ada Okafor",
    email: "customer@mablewave.demo",
    password: "Customer@2026",
    role: "CUSTOMER",
    title: "Customer · Acme Finance",
    id: 4,
    clientId: 1,
  },
  agent: {
    name: "David Eze",
    email: "agent@mablewave.demo",
    password: "Agent@2026",
    role: "SUPPORT_AGENT",
    title: "L1 Support Agent",
    id: 2,
    staffId: 2,
  },
  manager: {
    name: "Chidinma Obi",
    email: "manager@mablewave.demo",
    password: "Manager@2026",
    role: "SUPPORT_MANAGER",
    title: "Support Manager",
    id: 3,
    staffId: 3,
  },
  admin: {
    name: "Amina Yusuf",
    email: "admin@mablewave.demo",
    password: "Admin@2026",
    role: "ADMINISTRATOR",
    title: "System Administrator",
    id: 1,
    staffId: 1,
  },
};
const sampleTickets = [
  {
    id: 1,
    ticketReference: "MW-2026-1042",
    subject: "Payment reconciliation totals do not match",
    description:
      "Daily settlement total differs from the transaction report after yesterday’s close.",
    status: "IN_PROGRESS",
    clientId: 1,
    clientName: "Acme Finance",
    clientSystemId: 1,
    clientSystemName: "PayFlow Core",
    categoryId: 1,
    categoryName: "Data discrepancy",
    priorityId: 1,
    priorityName: "Critical",
    assignedStaffId: 2,
    assignedStaffName: "David Eze",
    createdById: 5,
    createdByName: "Ada Okafor",
    createdAt: "2026-08-22T08:42:00",
    dueAt: "2026-08-22T16:42:00",
    slaBreached: false,
  },
  {
    id: 2,
    ticketReference: "MW-2026-1038",
    subject: "Unable to generate monthly compliance report",
    description: "Report export stays on processing and never downloads.",
    status: "WAITING_FOR_CUSTOMER",
    clientId: 2,
    clientName: "Northstar Logistics",
    clientSystemName: "FleetOps",
    categoryName: "Reporting",
    priorityName: "High",
    assignedStaffName: "Emeka John",
    createdAt: "2026-08-21T14:20:00",
    dueAt: "2026-08-23T14:20:00",
    slaBreached: false,
  },
  {
    id: 3,
    ticketReference: "MW-2026-1031",
    subject: "Intermittent API timeout on checkout",
    description: "Several 504 responses observed during peak traffic.",
    status: "ESCALATED",
    clientName: "Cedar Retail",
    clientSystemName: "Commerce API",
    categoryName: "Performance",
    priorityName: "Critical",
    assignedStaffName: "David Eze",
    createdAt: "2026-08-20T09:10:00",
    dueAt: "2026-08-21T09:10:00",
    slaBreached: true,
  },
  {
    id: 4,
    ticketReference: "MW-2026-1027",
    subject: "New user cannot complete first login",
    description: "Activation link returns an expired-token response.",
    status: "OPEN",
    clientName: "Acme Finance",
    clientSystemName: "Client Portal",
    categoryName: "Access",
    priorityName: "Medium",
    assignedStaffName: null,
    createdAt: "2026-08-19T11:35:00",
    dueAt: "2026-08-24T11:35:00",
    slaBreached: false,
  },
  {
    id: 5,
    ticketReference: "MW-2026-1019",
    subject: "Incorrect branch shown on dashboard",
    description: "Dashboard displays the former branch assignment.",
    status: "RESOLVED",
    clientName: "BluePeak Health",
    clientSystemName: "Insight BI",
    categoryName: "Configuration",
    priorityName: "Low",
    assignedStaffName: "Ifeanyi Nwosu",
    createdAt: "2026-08-18T10:05:00",
    resolvedAt: "2026-08-21T15:12:00",
    slaBreached: false,
  },
];
const sampleClients = [
  {
    id: 1,
    companyName: "Acme Finance",
    contactPerson: "Ada Okafor",
    email: "support@acme.ng",
    phoneNumber: "+234 803 200 4410",
    status: "ACTIVE",
    systems: 3,
  },
  {
    id: 2,
    companyName: "Northstar Logistics",
    contactPerson: "Tomi Adebayo",
    email: "it@northstar.ng",
    phoneNumber: "+234 809 420 1187",
    status: "ACTIVE",
    systems: 2,
  },
  {
    id: 3,
    companyName: "Cedar Retail",
    contactPerson: "Bola James",
    email: "ops@cedarretail.ng",
    phoneNumber: "+234 802 111 9044",
    status: "ACTIVE",
    systems: 4,
  },
  {
    id: 4,
    companyName: "BluePeak Health",
    contactPerson: "Nneka Udo",
    email: "technology@bluepeak.ng",
    phoneNumber: "+234 706 438 2011",
    status: "SUSPENDED",
    systems: 1,
  },
];
const sampleStaff = [
  {
    id: 1,
    userId: 1,
    userName: "Amina Yusuf",
    jobTitle: "System Administrator",
    department: "Technology",
    status: "ACTIVE",
    available: true,
  },
  {
    id: 2,
    userId: 2,
    userName: "David Eze",
    jobTitle: "L1 Support Agent",
    department: "Customer Success",
    status: "ACTIVE",
    available: true,
  },
  {
    id: 3,
    userId: 3,
    userName: "Chidinma Obi",
    jobTitle: "Support Manager",
    department: "Customer Success",
    status: "ACTIVE",
    available: true,
  },
  {
    id: 4,
    userId: 4,
    userName: "Emeka John",
    jobTitle: "Support Engineer",
    department: "Engineering",
    status: "ACTIVE",
    available: false,
  },
];
const catalogs = {
  categories: [
    { id: 1, name: "Login Issue" },
    { id: 2, name: "Payment Issue" },
    { id: 3, name: "Performance Issue" },
    { id: 4, name: "Data Issue" },
    { id: 5, name: "Feature Request" },
    { id: 6, name: "Security Incident" },
    { id: 7, name: "General Enquiry" },
  ],
  priorities: [
    { id: 4, name: "Critical" },
    { id: 3, name: "High" },
    { id: 2, name: "Medium" },
    { id: 1, name: "Low" },
  ],
  systems: [
    { id: 1, systemName: "PayFlow Core", clientId: 1 },
    { id: 2, systemName: "Client Portal", clientId: 1 },
  ],
};

async function request(path, options) {
  const r = await fetch(API + path, {
    headers: {
      "Content-Type": "application/json",
      ...(options?.headers || {}),
    },
    ...options,
  });
  if (!r.ok) {
    let m = "Request failed";
    try {
      const e = await r.json();
      m = e.message || e.error || m;
    } catch {}
    throw new Error(m);
  }
  return r.status === 204 ? null : r.json();
}
const pretty = (s) =>
  String(s || "")
    .replaceAll("_", " ")
    .toLowerCase()
    .replace(/\b\w/g, (c) => c.toUpperCase());
const fmt = (d) =>
  d
    ? new Intl.DateTimeFormat("en-NG", {
        day: "2-digit",
        month: "short",
        year: "numeric",
      }).format(new Date(d))
    : "—";
const cx = (...a) => a.filter(Boolean).join(" ");
const downloadCsv = (filename, rows) => {
  const csv = rows
    .map((row) =>
      row
        .map((value) => `"${String(value ?? "").replaceAll('"', '""')}"`)
        .join(","),
    )
    .join("\n");
  const url = URL.createObjectURL(new Blob([csv], { type: "text/csv" }));
  const link = document.createElement("a");
  link.href = url;
  link.download = filename;
  link.click();
  URL.revokeObjectURL(url);
};
function Avatar({ name, small = false }) {
  return (
    <span className={cx("avatar", small && "avatar-sm")}>
      {name
        ?.split(" ")
        .map((x) => x[0])
        .slice(0, 2)
        .join("")}
    </span>
  );
}
function Badge({ value }) {
  const k = String(value || "").toLowerCase();
  return (
    <span className={"badge " + k}>
      {k === "critical" && <Zap size={11} />}
      <i />
      {pretty(value)}
    </span>
  );
}
function Modal({ title, children, onClose, wide = false }) {
  return (
    <div
      className="overlay"
      onMouseDown={(e) => e.target === e.currentTarget && onClose()}
    >
      <div className={cx("modal", wide && "wide")}>
        <div className="modal-head">
          <div>
            <span className="eyebrow">SupportDesk</span>
            <h2>{title}</h2>
          </div>
          <button className="icon-btn" onClick={onClose}>
            <X size={20} />
          </button>
        </div>
        {children}
      </div>
    </div>
  );
}
function Toast({ message, onDone }) {
  useEffect(() => {
    const t = setTimeout(onDone, 3000);
    return () => clearTimeout(t);
  }, []);
  return (
    <div className="toast">
      <CheckCircle2 size={18} />
      {message}
    </div>
  );
}

function Login({ onLogin }) {
  const [email, setEmail] = useState("admin@mablewave.demo"),
    [password, setPassword] = useState("Admin@2026"),
    [showDemo, setShowDemo] = useState(false),
    [showPassword, setShowPassword] = useState(false),
    [error, setError] = useState("");
  const submit = (e) => {
    e.preventDefault();
    const u = Object.values(demoUsers).find(
      (x) =>
        x.email.toLowerCase() === email.trim().toLowerCase() &&
        x.password === password,
    );
    if (!u) {
      setError(
        "Incorrect email or password. Select a role account below to fill its credentials.",
      );
      return;
    }
    setError("");
    onLogin(u);
  };
  return (
    <main className="login-page">
      <section className="login-brand">
        <div className="brand-mark">
          <LifeBuoy />
        </div>
        <div className="brand-word">
          Mablewave <strong>SupportDesk</strong>
        </div>
        <div className="login-copy">
          <span className="eyebrow light">Enterprise support, simplified</span>
          <h1>
            Resolve issues.
            <br />
            <em>Build trust.</em>
          </h1>
          <p>
            A single workspace for customers and support teams to track every
            request, meet every SLA, and deliver dependable service.
          </p>
          <div className="trust">
            <span>
              <ShieldCheck />
              Secure access
            </span>
            <span>
              <Activity />
              Real-time tracking
            </span>
            <span>
              <Headphones />
              Human support
            </span>
          </div>
        </div>
        <div className="login-foot">© 2026 Mablewave Technologies Ltd.</div>
      </section>
      <section className="login-panel">
        <form className="login-card" onSubmit={submit}>
          <div className="mobile-brand">
            <LifeBuoy />
            SupportDesk
          </div>
          <span className="eyebrow">Welcome back</span>
          <h2>Sign in to your workspace</h2>
          <p>Enter your details to continue to SupportDesk.</p>
          <label>
            Work email
            <input
              type="email"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              placeholder="you@company.com"
            />
          </label>
          <label>
            Password
            <div className="input-icon">
              <input
                type={showPassword ? "text" : "password"}
                value={password}
                onChange={(e) => setPassword(e.target.value)}
              />
              <button
                type="button"
                className="input-eye"
                aria-label={showPassword ? "Hide password" : "Show password"}
                onClick={() => setShowPassword(!showPassword)}
              >
                <Eye size={18} />
              </button>
            </div>
          </label>
          <div className="form-row">
            <label className="check">
              <input type="checkbox" /> Remember me
            </label>
            <button
              type="button"
              className="link"
              onClick={() =>
                setError(
                  "For this classroom demo, select an account below to restore its credentials.",
                )
              }
            >
              Forgot password?
            </button>
          </div>
          {error && <div className="error">{error}</div>}
          <button className="primary full">
            Sign in <ChevronRight size={18} />
          </button>
          <div className="demo">
            <button type="button" onClick={() => setShowDemo(!showDemo)}>
              Presentation accounts <ChevronDown size={15} />
            </button>
            {showDemo && (
              <div className="demo-list">
                {Object.values(demoUsers).map((u) => (
                  <button
                    type="button"
                    key={u.email}
                    onClick={() => {
                      setEmail(u.email);
                      setPassword(u.password);
                      setError("");
                    }}
                  >
                    <Avatar name={u.name} small />
                    <span>
                      <b>{u.name}</b>
                      <small>
                        {pretty(u.role)} · {u.email} · {u.password}
                      </small>
                    </span>
                  </button>
                ))}
              </div>
            )}
            <small>
              Select a role to fill its distinct email and password.
            </small>
          </div>
        </form>
      </section>
    </main>
  );
}

const navByRole = {
  CUSTOMER: [
    ["Overview", "/", LayoutDashboard],
    ["My tickets", "/tickets", Ticket],
    ["Create ticket", "/tickets/new", Plus],
  ],
  SUPPORT_AGENT: [
    ["Overview", "/", LayoutDashboard],
    ["Ticket queue", "/tickets", Ticket],
    ["Clients", "/clients", Building2],
  ],
  SUPPORT_MANAGER: [
    ["Overview", "/", LayoutDashboard],
    ["All tickets", "/tickets", Ticket],
    ["Clients", "/clients", Building2],
    ["Team", "/team", Users],
    ["Reports", "/reports", BarChart3],
  ],
  ADMINISTRATOR: [
    ["Overview", "/", LayoutDashboard],
    ["All tickets", "/tickets", Ticket],
    ["Clients", "/clients", Building2],
    ["Team & users", "/team", Users],
    ["Configuration", "/settings", Settings],
    ["Audit log", "/audit", FileText],
  ],
};
function Shell({ user, onLogout, children }) {
  const loc = useLocation(),
    navigate = useNavigate(),
    [mobile, setMobile] = useState(false),
    [panel, setPanel] = useState("");
  return (
    <div className="app-shell">
      <aside className={cx("sidebar", mobile && "open")}>
        <div className="side-brand">
          <span>
            <LifeBuoy />
          </span>
          <div>
            Mablewave<b>SupportDesk</b>
          </div>
          <button onClick={() => setMobile(false)}>
            <X />
          </button>
        </div>
        <div className="workspace">
          <span>MW</span>
          <div>
            <b>Mablewave Technologies</b>
            <small>Support workspace</small>
          </div>
        </div>
        <nav>
          {navByRole[user.role].map(([label, path, Icon]) => (
            <button
              className={cx(
                loc.pathname === path ||
                  (path !== "/" && loc.pathname.startsWith(path))
                  ? "active"
                  : "",
              )}
              onClick={() => {
                navigate(path);
                setMobile(false);
              }}
              key={label}
            >
              <Icon size={19} />
              {label}
            </button>
          ))}
        </nav>
        <div className="side-bottom">
          <button onClick={() => setPanel("help")}>
            <Settings size={18} />
            Help & support
          </button>
          <div className="profile">
            <Avatar name={user.name} />
            <div>
              <b>{user.name}</b>
              <small>{user.title}</small>
            </div>
            <button onClick={onLogout} title="Log out">
              <LogOut size={17} />
            </button>
          </div>
        </div>
      </aside>
      <div className="main">
        <header>
          <button className="mobile-menu" onClick={() => setMobile(true)}>
            <Menu />
          </button>
          <div className="crumb">
            <span>SupportDesk</span>
            <ChevronRight size={14} />
            <b>{pageName(loc.pathname)}</b>
          </div>
          <div className="header-actions">
            <button
              className="icon-btn"
              title="Search tickets"
              onClick={() => navigate("/tickets")}
            >
              <Search size={20} />
            </button>
            <button
              className="icon-btn notify"
              title="Notifications"
              onClick={() => setPanel("notifications")}
            >
              <Bell size={20} />
              <i />
            </button>
            <Avatar name={user.name} small />
          </div>
        </header>
        <div className="page">{children}</div>
      </div>
      {panel === "help" && (
        <Modal title="Help & support" onClose={() => setPanel("")}>
          <div className="modal-body">
            <p>
              For assistance with this demonstration, email
              <a href="mailto:support@runsite.app"> support@runsite.app</a>.
            </p>
            <div className="modal-actions">
              <button className="primary" onClick={() => setPanel("")}>
                Close
              </button>
            </div>
          </div>
        </Modal>
      )}
      {panel === "notifications" && (
        <Modal title="Notifications" onClose={() => setPanel("")}>
          <div className="modal-body activity-list">
            <div>
              <span>
                <Bell />
              </span>
              <p>
                <b>Welcome, {user.name}</b>
                <small>Your {pretty(user.role)} workspace is ready.</small>
              </p>
            </div>
            <div>
              <span>
                <Ticket />
              </span>
              <p>
                <b>Ticket queue connected</b>
                <small>Updates are loaded from the Railway API.</small>
              </p>
            </div>
          </div>
        </Modal>
      )}
    </div>
  );
}
function pageName(p) {
  if (p.includes("/tickets/new")) return "Create ticket";
  if (/^\/tickets\/\d/.test(p)) return "Ticket details";
  return (
    {
      "/": "Overview",
      "/tickets": "Tickets",
      "/clients": "Clients",
      "/team": "Team & users",
      "/reports": "Reports",
      "/settings": "Configuration",
      "/audit": "Audit log",
    }[p] || "SupportDesk"
  );
}

function Dashboard({ user, tickets, onNew }) {
  const navigate = useNavigate();
  const customer = user.role === "CUSTOMER",
    manager = ["SUPPORT_MANAGER", "ADMINISTRATOR"].includes(user.role);
  const visible = customer
    ? tickets.filter(
        (t) => t.clientId === user.clientId || t.clientName === "Acme Finance",
      )
    : tickets;
  const counts = {
    open: visible.filter((t) => !["RESOLVED", "CLOSED"].includes(t.status))
      .length,
    progress: visible.filter((t) => t.status === "IN_PROGRESS").length,
    waiting: visible.filter((t) => t.status === "WAITING_FOR_CUSTOMER").length,
    breached: visible.filter((t) => t.slaBreached).length,
  };
  return (
    <>
      <div className="page-title">
        <div>
          <span className="eyebrow">
            {new Intl.DateTimeFormat("en-NG", { dateStyle: "full" }).format(
              new Date(),
            )}
          </span>
          <h1>
            {customer
              ? "Welcome back"
              : `Good evening, ${user.name.split(" ")[0]}`}
          </h1>
          <p>
            {customer
              ? "Here’s the latest on your support requests."
              : "Here’s what needs your attention across the support desk."}
          </p>
        </div>
        <button className="primary" onClick={onNew}>
          <Plus size={18} />
          {customer ? "Create a ticket" : "New ticket"}
        </button>
      </div>
      <div className="metrics">
        <Metric
          label={
            customer
              ? "Active tickets"
              : manager
                ? "Open tickets"
                : "Assigned to me"
          }
          value={counts.open}
          icon={Ticket}
          tone="navy"
          delta={manager ? "12% from last week" : "2 updated today"}
        />
        <Metric
          label="In progress"
          value={counts.progress}
          icon={Activity}
          tone="blue"
          delta="Actively being worked"
        />
        <Metric
          label="Waiting on customer"
          value={counts.waiting}
          icon={Clock3}
          tone="amber"
          delta="Follow-up required"
        />
        <Metric
          label={manager ? "SLA breached" : "Needs attention"}
          value={counts.breached}
          icon={AlertTriangle}
          tone="red"
          delta={
            counts.breached ? "Immediate action needed" : "Everything on track"
          }
        />
      </div>
      <div className="dash-grid">
        <section className="card span2">
          <div className="card-head">
            <div>
              <h3>{customer ? "Your recent tickets" : "Priority queue"}</h3>
              <p>
                {customer
                  ? "Updates across your requests"
                  : "Tickets requiring immediate attention"}
              </p>
            </div>
            <button className="link" onClick={() => navigate("/tickets")}>
              View all <ChevronRight size={15} />
            </button>
          </div>
          <TicketTable tickets={visible.slice(0, 5)} compact />
        </section>
        <section className="card">
          <div className="card-head">
            <div>
              <h3>SLA health</h3>
              <p>Current service performance</p>
            </div>
            <MoreHorizontal />
          </div>
          <div className="donut-wrap">
            <div className="donut">
              <b>92%</b>
              <small>within SLA</small>
            </div>
          </div>
          <div className="legend">
            <span>
              <i className="green" />
              Within SLA <b>24</b>
            </span>
            <span>
              <i className="amber" />
              At risk <b>3</b>
            </span>
            <span>
              <i className="red" />
              Breached <b>{counts.breached}</b>
            </span>
          </div>
        </section>
        <section className="card span2">
          <div className="card-head">
            <div>
              <h3>{manager ? "Ticket volume" : "Recent activity"}</h3>
              <p>
                {manager
                  ? "Created versus resolved · last 7 days"
                  : "Latest events on your tickets"}
              </p>
            </div>
            <button className="ghost">
              Last 7 days <ChevronDown size={14} />
            </button>
          </div>
          {manager ? <BarChart /> : <ActivityList />}
        </section>
        <section className="card">
          <div className="card-head">
            <div>
              <h3>{manager ? "Team workload" : "Quick actions"}</h3>
              <p>{manager ? "Active assignments" : "Common support tasks"}</p>
            </div>
          </div>
          {manager ? (
            <Workload />
          ) : (
            <div className="quick">
              <button onClick={onNew}>
                <Plus />
                Create new ticket
              </button>
              <button onClick={() => navigate("/tickets")}>
                <Search />
                Track a ticket
              </button>
              <button
                onClick={() =>
                  (window.location.href = "mailto:support@runsite.app")
                }
              >
                <MessageSquare />
                Contact support
              </button>
            </div>
          )}
        </section>
      </div>
    </>
  );
}
function Metric({ label, value, icon: Icon, tone, delta }) {
  return (
    <div className="metric card">
      <div className={"metric-icon " + tone}>
        <Icon />
      </div>
      <div>
        <span>{label}</span>
        <strong>{value}</strong>
        <small>{delta}</small>
      </div>
    </div>
  );
}
function BarChart() {
  const a = [44, 62, 48, 76, 58, 83, 66],
    b = [31, 45, 51, 60, 68, 55, 72];
  return (
    <div className="chart">
      <div className="chart-key">
        <span>
          <i className="blue" />
          Created
        </span>
        <span>
          <i className="green" />
          Resolved
        </span>
      </div>
      <div className="bars">
        {a.map((x, i) => (
          <div className="bar-day" key={i}>
            <div>
              <i style={{ height: x + "%" }} />
              <i style={{ height: b[i] + "%" }} />
            </div>
            <small>
              {["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"][i]}
            </small>
          </div>
        ))}
      </div>
    </div>
  );
}
function ActivityList() {
  return (
    <div className="activity-list">
      {[
        [
          "Ticket status changed to In progress",
          "MW-2026-1042",
          "8 minutes ago",
          Activity,
        ],
        [
          "Support replied to your ticket",
          "MW-2026-1027",
          "1 hour ago",
          MessageSquare,
        ],
        [
          "Ticket marked as resolved",
          "MW-2026-1019",
          "Yesterday",
          CheckCircle2,
        ],
      ].map(([a, b, c, I]) => (
        <div>
          <span>
            <I />
          </span>
          <p>
            <b>{a}</b>
            <small>
              {b} · {c}
            </small>
          </p>
        </div>
      ))}
    </div>
  );
}
function Workload() {
  return (
    <div className="workload">
      {sampleStaff.slice(1).map((s, i) => (
        <div>
          <Avatar name={s.userName} small />
          <span>
            <b>{s.userName}</b>
            <small>{s.jobTitle}</small>
          </span>
          <div>
            <i style={{ width: [80, 55, 35][i] + "%" }} />
          </div>
          <strong>{[8, 5, 3][i]}</strong>
        </div>
      ))}
    </div>
  );
}

function TicketTable({ tickets, compact = false }) {
  const nav = useNavigate();
  return (
    <div className="table-wrap">
      <table>
        <thead>
          <tr>
            <th>Ticket</th>
            <th>Status</th>
            {!compact && <th>Client / System</th>}
            <th>Priority</th>
            <th>Assignee</th>
            {!compact && <th>Created</th>}
            <th />
          </tr>
        </thead>
        <tbody>
          {tickets.map((t) => (
            <tr key={t.id} onClick={() => nav("/tickets/" + t.id)}>
              <td>
                <b>{t.ticketReference}</b>
                <span>{t.subject}</span>
              </td>
              <td>
                <Badge value={t.status} />
              </td>
              {!compact && (
                <td>
                  <b>{t.clientName}</b>
                  <span>{t.clientSystemName}</span>
                </td>
              )}
              <td>
                <Badge value={t.priorityName} />
              </td>
              <td>
                {t.assignedStaffName ? (
                  <span className="person">
                    <Avatar name={t.assignedStaffName} small />
                    {t.assignedStaffName}
                  </span>
                ) : (
                  <span className="muted">Unassigned</span>
                )}
              </td>
              {!compact && <td>{fmt(t.createdAt)}</td>}
              <td>
                <ChevronRight size={17} />
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      {!tickets.length && <Empty title="No tickets found" />}
    </div>
  );
}
function Tickets({ tickets, user }) {
  const [q, setQ] = useState(""),
    [status, setStatus] = useState("ALL");
  const nav = useNavigate();
  const list = useMemo(
    () =>
      tickets.filter(
        (t) =>
          (user.role !== "CUSTOMER" ||
            t.clientId === user.clientId ||
            t.clientName === "Acme Finance") &&
          (status === "ALL" || t.status === status) &&
          `${t.ticketReference} ${t.subject} ${t.clientName}`
            .toLowerCase()
            .includes(q.toLowerCase()),
      ),
    [tickets, q, status, user],
  );
  return (
    <>
      <div className="page-title">
        <div>
          <span className="eyebrow">Ticket management</span>
          <h1>{user.role === "CUSTOMER" ? "My tickets" : "Ticket queue"}</h1>
          <p>{list.length} tickets in your current view.</p>
        </div>
        <button className="primary" onClick={() => nav("/tickets/new")}>
          <Plus size={18} />
          New ticket
        </button>
      </div>
      <section className="card data-card">
        <div className="toolbar">
          <div className="search">
            <Search />
            <input
              placeholder="Search reference, subject or client..."
              value={q}
              onChange={(e) => setQ(e.target.value)}
            />
          </div>
          <select value={status} onChange={(e) => setStatus(e.target.value)}>
            <option value="ALL">All statuses</option>
            {[
              "OPEN",
              "ASSIGNED",
              "IN_PROGRESS",
              "WAITING_FOR_CUSTOMER",
              "ESCALATED",
              "RESOLVED",
              "CLOSED",
            ].map((x) => (
              <option key={x} value={x}>
                {pretty(x)}
              </option>
            ))}
          </select>
          <button
            className="ghost"
            onClick={() => {
              setQ("");
              setStatus("ALL");
            }}
            title="Clear all filters"
          >
            <SlidersHorizontal size={16} />
            Clear filters
          </button>
          <button
            className="icon-btn"
            title="Export visible tickets"
            onClick={() =>
              downloadCsv("tickets.csv", [
                [
                  "Reference",
                  "Subject",
                  "Status",
                  "Client",
                  "Priority",
                  "Assignee",
                ],
                ...list.map((t) => [
                  t.ticketReference,
                  t.subject,
                  t.status,
                  t.clientName,
                  t.priorityName,
                  t.assignedStaffName,
                ]),
              ])
            }
          >
            <Download size={18} />
          </button>
        </div>
        <TicketTable tickets={list} />
        <div className="pagination">
          <span>
            Showing 1–{list.length} of {list.length}
          </span>
          <div>
            <button disabled>Previous</button>
            <button className="active">1</button>
            <button disabled>Next</button>
          </div>
        </div>
      </section>
    </>
  );
}

function NewTicket({ user, onCreated }) {
  const nav = useNavigate(),
    [form, setForm] = useState({
      subject: "",
      description: "",
      clientId: user.clientId || 1,
      clientSystemId: 1,
      categoryId: 1,
      priorityId: 2,
      createdById: user.id,
    }),
    [saving, setSaving] = useState(false),
    [fileName, setFileName] = useState(""),
    [err, setErr] = useState("");
  const set = (k, v) => setForm({ ...form, [k]: v });
  const submit = async (e) => {
    e.preventDefault();
    setSaving(true);
    try {
      setErr("");
      const t = await request("/tickets", {
        method: "POST",
        body: JSON.stringify({
          ...form,
          ...Object.fromEntries(
            [
              "clientId",
              "clientSystemId",
              "categoryId",
              "priorityId",
              "createdById",
            ].map((k) => [k, Number(form[k])]),
          ),
        }),
      });
      onCreated(t);
      nav("/tickets/" + t.id);
    } catch (e) {
      setErr(e.message);
    } finally {
      setSaving(false);
    }
  };
  return (
    <>
      <button className="back" onClick={() => nav("/tickets")}>
        <ArrowLeft />
        Back to tickets
      </button>
      <div className="page-title">
        <div>
          <span className="eyebrow">New support request</span>
          <h1>Create a ticket</h1>
          <p>Give the support team enough detail to investigate effectively.</p>
        </div>
      </div>
      <form className="form-layout" onSubmit={submit}>
        <section className="card form-card">
          <div className="section-title">
            <span>01</span>
            <div>
              <h3>Issue details</h3>
              <p>Tell us what happened and where.</p>
            </div>
          </div>
          {user.role !== "CUSTOMER" && (
            <label>
              Client
              <select
                value={form.clientId}
                onChange={(e) => set("clientId", e.target.value)}
              >
                {sampleClients
                  .filter((c) => c.status === "ACTIVE")
                  .map((c) => (
                    <option value={c.id}>{c.companyName}</option>
                  ))}
              </select>
            </label>
          )}
          <div className="two-col">
            <label>
              Affected system
              <select
                value={form.clientSystemId}
                onChange={(e) => set("clientSystemId", e.target.value)}
              >
                {catalogs.systems.map((s) => (
                  <option value={s.id}>{s.systemName}</option>
                ))}
              </select>
            </label>
            <label>
              Category
              <select
                value={form.categoryId}
                onChange={(e) => set("categoryId", e.target.value)}
              >
                {catalogs.categories.map((c) => (
                  <option value={c.id}>{c.name}</option>
                ))}
              </select>
            </label>
          </div>
          <label>
            Subject
            <input
              required
              maxLength="250"
              value={form.subject}
              onChange={(e) => set("subject", e.target.value)}
              placeholder="A clear, concise summary of the issue"
            />
            <small>{form.subject.length}/250</small>
          </label>
          <label>
            Description
            <textarea
              required
              rows="7"
              value={form.description}
              onChange={(e) => set("description", e.target.value)}
              placeholder="What did you expect to happen? What actually happened? Include any error messages or steps to reproduce..."
            />
          </label>
        </section>
        <aside>
          <section className="card form-card">
            <div className="section-title">
              <span>02</span>
              <div>
                <h3>Priority</h3>
                <p>How much is this affecting work?</p>
              </div>
            </div>
            <div className="priority-list">
              {catalogs.priorities.map((p, i) => (
                <label className={form.priorityId == p.id ? "selected" : ""}>
                  <input
                    type="radio"
                    name="p"
                    checked={form.priorityId == p.id}
                    onChange={() => set("priorityId", p.id)}
                  />
                  <i className={p.name.toLowerCase()} />
                  <span>
                    <b>{p.name}</b>
                    <small>
                      {
                        [
                          "Service unavailable or severe business impact",
                          "Major feature unavailable; no easy workaround",
                          "Limited impact; a workaround exists",
                          "Question or minor inconvenience",
                        ][i]
                      }
                    </small>
                  </span>
                </label>
              ))}
            </div>
          </section>
          <section className="card upload">
            <Paperclip />
            <b>Add supporting files</b>
            <span>PNG, JPG, PDF, DOCX up to 10 MB</span>
            <label className="ghost file-picker">
              Choose files
              <input
                type="file"
                accept=".png,.jpg,.jpeg,.pdf,.docx"
                onChange={(e) => setFileName(e.target.files?.[0]?.name || "")}
              />
            </label>
            {fileName && <small>Selected: {fileName} (metadata demo)</small>}
          </section>
          {err && <div className="error">{err}</div>}
          <div className="form-actions">
            <button
              type="button"
              className="ghost"
              onClick={() => nav("/tickets")}
            >
              Cancel
            </button>
            <button className="primary" disabled={saving}>
              {saving ? "Creating..." : "Create ticket"}
              <Send size={16} />
            </button>
          </div>
        </aside>
      </form>
    </>
  );
}

function TicketDetail({ tickets, user, onUpdate }) {
  const { id } = useParams(),
    nav = useNavigate(),
    ticket = tickets.find((t) => String(t.id) === id) || tickets[0],
    [tab, setTab] = useState("conversation"),
    [comment, setComment] = useState(""),
    [toast, setToast] = useState(""),
    [assign, setAssign] = useState(false),
    [selectedStaff, setSelectedStaff] = useState(2),
    [visibility, setVisibility] = useState("PUBLIC"),
    staffUser = user.role !== "CUSTOMER";
  const status = async (s) => {
    try {
      const updated = await request(`/tickets/${ticket.id}/status/${s}`, {
        method: "PUT",
      });
      onUpdate(updated);
      setToast(`Ticket moved to ${pretty(s)}`);
    } catch (error) {
      setToast(error.message);
    }
  };
  const send = async (e) => {
    e.preventDefault();
    if (!comment.trim()) return;
    try {
      await request("/ticket-comments", {
        method: "POST",
        body: JSON.stringify({
          message: comment,
          visibility,
          ticketId: ticket.id,
          authorId: user.id,
        }),
      });
      setToast(
        `${visibility === "INTERNAL" ? "Internal note" : "Reply"} posted successfully`,
      );
      setComment("");
    } catch (error) {
      setToast(error.message);
    }
  };
  return (
    <>
      <button className="back" onClick={() => nav("/tickets")}>
        <ArrowLeft />
        Back to tickets
      </button>
      <div className="detail-head">
        <div>
          <div>
            <Badge value={ticket.status} />
            {ticket.slaBreached && <Badge value="SLA breached" />}
            <span>{ticket.ticketReference}</span>
          </div>
          <h1>{ticket.subject}</h1>
          <p>
            Opened by {ticket.createdByName || "Customer"} on{" "}
            {fmt(ticket.createdAt)} · {ticket.clientName}
          </p>
        </div>
        <div className="detail-actions">
          {staffUser && (
            <button className="ghost" onClick={() => setAssign(true)}>
              <Users size={16} />
              {ticket.assignedStaffName ? "Reassign" : "Assign"}
            </button>
          )}
          {staffUser && ["OPEN", "ASSIGNED"].includes(ticket.status) && (
            <button className="primary" onClick={() => status("IN_PROGRESS")}>
              <Activity size={16} />
              Start work
            </button>
          )}
          {staffUser && ticket.status === "IN_PROGRESS" && (
            <button className="primary" onClick={() => status("RESOLVED")}>
              <Check size={16} />
              Resolve
            </button>
          )}
          {user.role === "CUSTOMER" && ticket.status === "RESOLVED" && (
            <button className="primary" onClick={() => status("CLOSED")}>
              <Check size={16} />
              Confirm resolution
            </button>
          )}
          <button
            className="icon-btn"
            title="Copy ticket reference"
            onClick={() => {
              navigator.clipboard?.writeText(ticket.ticketReference);
              setToast("Ticket reference copied");
            }}
          >
            <MoreHorizontal />
          </button>
        </div>
      </div>
      <div className="detail-grid">
        <section className="card conversation">
          <div className="tabs">
            <button
              className={tab === "conversation" ? "active" : ""}
              onClick={() => setTab("conversation")}
            >
              Conversation <span>3</span>
            </button>
            <button
              className={tab === "activity" ? "active" : ""}
              onClick={() => setTab("activity")}
            >
              Activity
            </button>
            <button
              className={tab === "attachments" ? "active" : ""}
              onClick={() => setTab("attachments")}
            >
              Attachments <span>1</span>
            </button>
          </div>
          {tab === "conversation" ? (
            <>
              <article className="message original">
                <div className="message-meta">
                  <Avatar name={ticket.createdByName || "Ada Okafor"} />
                  <div>
                    <b>{ticket.createdByName || "Ada Okafor"}</b>
                    <span>Customer · {fmt(ticket.createdAt)}</span>
                  </div>
                  <Badge value="Original request" />
                </div>
                <p>{ticket.description}</p>
              </article>
              <div className="timeline-item">
                <span>
                  <Activity />
                </span>
                <p>
                  Status changed from <b>Open</b> to <b>In progress</b>
                  <small>David Eze · Today at 9:18 AM</small>
                </p>
              </div>
              <article className="message">
                <div className="message-meta">
                  <Avatar name="David Eze" />
                  <div>
                    <b>David Eze</b>
                    <span>Support Agent · Today at 9:26 AM</span>
                  </div>
                </div>
                <p>
                  Thanks for reporting this. I’ve reproduced the discrepancy and
                  I’m comparing the settlement batch against the transaction
                  ledger. I’ll share an update shortly.
                </p>
              </article>
              <article className="message internal">
                <div className="message-meta">
                  <Avatar name="David Eze" />
                  <div>
                    <b>David Eze</b>
                    <span>Internal note · Today at 10:04 AM</span>
                  </div>
                  <Badge value="Staff only" />
                </div>
                <p>
                  Initial finding: two webhook retries may have been counted
                  twice in the reconciliation view. Engineering trace attached.
                </p>
              </article>
              <form className="reply" onSubmit={send}>
                <div>
                  <button
                    type="button"
                    className={visibility === "PUBLIC" ? "active" : ""}
                    onClick={() => setVisibility("PUBLIC")}
                  >
                    Public reply
                  </button>
                  {staffUser && (
                    <button
                      type="button"
                      className={visibility === "INTERNAL" ? "active" : ""}
                      onClick={() => setVisibility("INTERNAL")}
                    >
                      Internal note
                    </button>
                  )}
                </div>
                <textarea
                  value={comment}
                  onChange={(e) => setComment(e.target.value)}
                  placeholder="Write a reply..."
                />
                <footer>
                  <button
                    type="button"
                    className="icon-btn"
                    title="Attachment metadata is available from the create-ticket form"
                    onClick={() =>
                      setToast(
                        "Use Create ticket to select attachment metadata",
                      )
                    }
                  >
                    <Paperclip />
                  </button>
                  <button className="primary">
                    Send reply <Send size={16} />
                  </button>
                </footer>
              </form>
            </>
          ) : tab === "activity" ? (
            <ActivityList />
          ) : (
            <div className="empty">
              <Paperclip />
              <b>No uploaded files</b>
              <span>
                Attachment metadata will appear here after upload support is
                configured.
              </span>
            </div>
          )}
        </section>
        <aside className="detail-aside">
          <section className="card">
            <h3>Ticket details</h3>
            <Info label="Client" value={ticket.clientName} />
            <Info label="System" value={ticket.clientSystemName} />
            <Info label="Category" value={ticket.categoryName} />
            <Info
              label="Priority"
              value={<Badge value={ticket.priorityName} />}
            />
            <Info
              label="Assignee"
              value={ticket.assignedStaffName || "Unassigned"}
            />
            <Info label="Created" value={fmt(ticket.createdAt)} />
          </section>
          <section
            className={cx("card sla-card", ticket.slaBreached && "danger")}
          >
            <div>
              <Clock3 />
              <h3>SLA performance</h3>
            </div>
            <Info label="First response" value="Met · 44 min" />
            <Info label="Resolution due" value={fmt(ticket.dueAt)} />
            <div className="progress">
              <i style={{ width: ticket.slaBreached ? "100%" : "68%" }} />
            </div>
            <small>
              {ticket.slaBreached
                ? "Resolution target breached"
                : "3h 18m remaining"}
            </small>
          </section>
        </aside>
      </div>
      {assign && (
        <Modal title="Assign ticket" onClose={() => setAssign(false)}>
          <div className="modal-body">
            <label>
              Assign to
              <select
                value={selectedStaff}
                onChange={(e) => setSelectedStaff(Number(e.target.value))}
              >
                {sampleStaff
                  .filter((s) => s.status === "ACTIVE")
                  .map((s) => (
                    <option value={s.id}>
                      {s.userName} · {s.jobTitle}
                    </option>
                  ))}
              </select>
            </label>
            <label>
              Assignment note
              <textarea
                rows="4"
                placeholder="Add context for the assignee..."
              />
            </label>
            <div className="modal-actions">
              <button className="ghost" onClick={() => setAssign(false)}>
                Cancel
              </button>
              <button
                className="primary"
                onClick={async () => {
                  try {
                    const updated = await request(
                      `/tickets/${ticket.id}/assign/${selectedStaff}`,
                      { method: "PUT" },
                    );
                    onUpdate(updated);
                    setAssign(false);
                    setToast("Ticket assigned successfully");
                  } catch (error) {
                    setToast(error.message);
                  }
                }}
              >
                Assign ticket
              </button>
            </div>
          </div>
        </Modal>
      )}
      {toast && <Toast message={toast} onDone={() => setToast("")} />}
    </>
  );
}
function Info({ label, value }) {
  return (
    <div className="info">
      <span>{label}</span>
      <b>{value}</b>
    </div>
  );
}

function Clients({ user }) {
  const [show, setShow] = useState(false),
    [q, setQ] = useState(""),
    [status, setStatus] = useState("ALL"),
    [clients, setClients] = useState(sampleClients),
    [selected, setSelected] = useState(null),
    [toast, setToast] = useState(""),
    [form, setForm] = useState({
      companyName: "",
      contactPerson: "",
      email: "",
      phoneNumber: "",
      address: "",
      status: "ACTIVE",
    });
  useEffect(() => {
    request("/clients")
      .then((data) => data.length && setClients(data))
      .catch(() => {});
  }, []);
  const list = clients.filter(
    (c) =>
      (status === "ALL" || c.status === status) &&
      c.companyName.toLowerCase().includes(q.toLowerCase()),
  );
  const createClient = async () => {
    try {
      const created = await request("/clients", {
        method: "POST",
        body: JSON.stringify(form),
      });
      setClients((items) => [...items, created]);
      setShow(false);
      setToast("Client created successfully");
    } catch (error) {
      setToast(error.message);
    }
  };
  return (
    <>
      <div className="page-title">
        <div>
          <span className="eyebrow">Organisations</span>
          <h1>Clients</h1>
          <p>Manage client organisations and their supported systems.</p>
        </div>
        {user.role === "ADMINISTRATOR" && (
          <button className="primary" onClick={() => setShow(true)}>
            <Plus />
            Add client
          </button>
        )}
      </div>
      <section className="card data-card">
        <div className="toolbar">
          <div className="search">
            <Search />
            <input
              value={q}
              onChange={(e) => setQ(e.target.value)}
              placeholder="Search clients..."
            />
          </div>
          <select value={status} onChange={(e) => setStatus(e.target.value)}>
            <option value="ALL">All statuses</option>
            <option value="ACTIVE">Active</option>
            <option value="SUSPENDED">Suspended</option>
          </select>
        </div>
        <div className="client-grid">
          {list.map((c) => (
            <article>
              <div className="client-logo">
                {c.companyName
                  .split(" ")
                  .map((x) => x[0])
                  .join("")}
              </div>
              <div className="client-title">
                <h3>{c.companyName}</h3>
                <Badge value={c.status} />
              </div>
              <p>
                <b>{c.contactPerson}</b>
                <span>{c.email}</span>
                <span>{c.phoneNumber}</span>
              </p>
              <footer>
                <span>
                  <MonitorCog /> {c.systems} supported systems
                </span>
                <button className="link" onClick={() => setSelected(c)}>
                  View details <ChevronRight />
                </button>
              </footer>
            </article>
          ))}
        </div>
      </section>
      {show && (
        <Modal title="Add a new client" onClose={() => setShow(false)}>
          <div className="modal-body">
            <div className="two-col">
              <label>
                Company name
                <input
                  required
                  value={form.companyName}
                  onChange={(e) =>
                    setForm({ ...form, companyName: e.target.value })
                  }
                  placeholder="e.g. Acme Limited"
                />
              </label>
              <label>
                Contact person
                <input
                  value={form.contactPerson}
                  onChange={(e) =>
                    setForm({ ...form, contactPerson: e.target.value })
                  }
                  placeholder="Full name"
                />
              </label>
            </div>
            <label>
              Work email
              <input
                required
                type="email"
                value={form.email}
                onChange={(e) => setForm({ ...form, email: e.target.value })}
                placeholder="contact@company.com"
              />
            </label>
            <div className="two-col">
              <label>
                Phone number
                <input
                  value={form.phoneNumber}
                  onChange={(e) =>
                    setForm({ ...form, phoneNumber: e.target.value })
                  }
                  placeholder="+234..."
                />
              </label>
              <label>
                Status
                <select
                  value={form.status}
                  onChange={(e) => setForm({ ...form, status: e.target.value })}
                >
                  <option value="ACTIVE">Active</option>
                  <option value="INACTIVE">Inactive</option>
                </select>
              </label>
            </div>
            <label>
              Office address
              <textarea
                rows="3"
                value={form.address}
                onChange={(e) => setForm({ ...form, address: e.target.value })}
              />
            </label>
            <div className="modal-actions">
              <button className="ghost" onClick={() => setShow(false)}>
                Cancel
              </button>
              <button
                className="primary"
                disabled={!form.companyName || !form.email}
                onClick={createClient}
              >
                Create client
              </button>
            </div>
          </div>
        </Modal>
      )}
      {selected && (
        <Modal title={selected.companyName} onClose={() => setSelected(null)}>
          <div className="modal-body">
            <Info label="Contact" value={selected.contactPerson || "—"} />
            <Info label="Email" value={selected.email} />
            <Info label="Phone" value={selected.phoneNumber || "—"} />
            <Info label="Status" value={<Badge value={selected.status} />} />
            <Info label="Address" value={selected.address || "Not supplied"} />
          </div>
        </Modal>
      )}
      {toast && <Toast message={toast} onDone={() => setToast("")} />}
    </>
  );
}

function Team({ user }) {
  const [invite, setInvite] = useState(false),
    [toast, setToast] = useState(""),
    [q, setQ] = useState("");
  const staff = sampleStaff.filter((s) =>
    `${s.userName} ${s.department}`.toLowerCase().includes(q.toLowerCase()),
  );
  return (
    <>
      <div className="page-title">
        <div>
          <span className="eyebrow">People & access</span>
          <h1>
            {user.role === "ADMINISTRATOR" ? "Team & users" : "Support team"}
          </h1>
          <p>Manage workload, availability and platform access.</p>
        </div>
        <button className="primary" onClick={() => setInvite(true)}>
          <Plus />
          Invite user
        </button>
      </div>
      <div className="metrics">
        <Metric
          label="Active users"
          value="18"
          icon={Users}
          tone="navy"
          delta="Across 4 roles"
        />
        <Metric
          label="Available now"
          value="11"
          icon={CheckCircle2}
          tone="blue"
          delta="61% of the team"
        />
        <Metric
          label="On leave"
          value="2"
          icon={Clock3}
          tone="amber"
          delta="This week"
        />
        <Metric
          label="Open assignments"
          value="34"
          icon={Ticket}
          tone="red"
          delta="1.9 per person"
        />
      </div>
      <section className="card data-card">
        <div className="toolbar">
          <div className="search">
            <Search />
            <input
              value={q}
              onChange={(e) => setQ(e.target.value)}
              placeholder="Search name or department..."
            />
          </div>
          <select>
            <option>All roles</option>
            <option>Support Agent</option>
            <option>Manager</option>
          </select>
        </div>
        <table>
          <thead>
            <tr>
              <th>Team member</th>
              <th>Role</th>
              <th>Department</th>
              <th>Availability</th>
              <th>Status</th>
              <th />
            </tr>
          </thead>
          <tbody>
            {staff.map((s) => (
              <tr>
                <td>
                  <span className="person">
                    <Avatar name={s.userName} />
                    <span>
                      <b>{s.userName}</b>
                      <small>user@mablewave.com</small>
                    </span>
                  </span>
                </td>
                <td>{s.jobTitle}</td>
                <td>{s.department}</td>
                <td>
                  <Badge value={s.available ? "Available" : "Busy"} />
                </td>
                <td>
                  <Badge value={s.status} />
                </td>
                <td>
                  <button
                    className="icon-btn"
                    title={`View ${s.userName}`}
                    onClick={() =>
                      setToast(`${s.userName}: ${s.jobTitle}, ${s.department}`)
                    }
                  >
                    <MoreHorizontal />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </section>
      {invite && (
        <Modal title="Invite a team member" onClose={() => setInvite(false)}>
          <form
            className="modal-body"
            onSubmit={(e) => {
              e.preventDefault();
              setInvite(false);
              setToast("Invitation prepared for this demonstration");
            }}
          >
            <label>
              Work email
              <input required type="email" placeholder="name@mablewave.com" />
            </label>
            <label>
              Role
              <select>
                <option>Support Agent</option>
                <option>Support Manager</option>
                <option>Administrator</option>
              </select>
            </label>
            <div className="modal-actions">
              <button
                type="button"
                className="ghost"
                onClick={() => setInvite(false)}
              >
                Cancel
              </button>
              <button className="primary">Send invitation</button>
            </div>
          </form>
        </Modal>
      )}
      {toast && <Toast message={toast} onDone={() => setToast("")} />}
    </>
  );
}
function Reports() {
  return (
    <>
      <div className="page-title">
        <div>
          <span className="eyebrow">Service intelligence</span>
          <h1>Reports & analytics</h1>
          <p>Measure team performance and service quality.</p>
        </div>
        <button
          className="primary"
          onClick={() =>
            downloadCsv("supportdesk-report.csv", [
              ["Metric", "Value"],
              ["First response", "42m"],
              ["Resolution time", "6.4h"],
              ["SLA attainment", "92%"],
              ["Customer rating", "4.7"],
            ])
          }
        >
          <Download />
          Export report
        </button>
      </div>
      <div className="metrics">
        <Metric
          label="First response"
          value="42m"
          icon={Clock3}
          tone="navy"
          delta="18% faster"
        />
        <Metric
          label="Resolution time"
          value="6.4h"
          icon={CheckCircle2}
          tone="blue"
          delta="0.8h improvement"
        />
        <Metric
          label="SLA attainment"
          value="92%"
          icon={ShieldCheck}
          tone="amber"
          delta="Target: 90%"
        />
        <Metric
          label="Customer rating"
          value="4.7"
          icon={Star}
          tone="red"
          delta="From 126 ratings"
        />
      </div>
      <div className="dash-grid">
        <section className="card span2">
          <div className="card-head">
            <div>
              <h3>Ticket volume</h3>
              <p>Created versus resolved</p>
            </div>
            <button className="ghost">
              Last 30 days <ChevronDown />
            </button>
          </div>
          <BarChart />
        </section>
        <section className="card">
          <div className="card-head">
            <div>
              <h3>By priority</h3>
              <p>Current distribution</p>
            </div>
          </div>
          <div className="distribution">
            {[
              ["Critical", 12],
              ["High", 28],
              ["Medium", 44],
              ["Low", 16],
            ].map(([x, n]) => (
              <div>
                <span>
                  {x}
                  <b>{n}%</b>
                </span>
                <i>
                  <em style={{ width: n + "%" }} />
                </i>
              </div>
            ))}
          </div>
        </section>
      </div>
    </>
  );
}
function SettingsPage() {
  const [tab, setTab] = useState("Priorities"),
    [adding, setAdding] = useState(false),
    [toast, setToast] = useState("");
  return (
    <>
      <div className="page-title">
        <div>
          <span className="eyebrow">Administration</span>
          <h1>Configuration</h1>
          <p>Manage the rules and catalogues that power SupportDesk.</p>
        </div>
      </div>
      <div className="settings-layout">
        <nav className="card settings-nav">
          {[
            "Priorities",
            "Categories",
            "SLA policies",
            "Roles & permissions",
            "Supported systems",
          ].map((x) => (
            <button
              className={tab === x ? "active" : ""}
              onClick={() => setTab(x)}
            >
              {x}
              <ChevronRight />
            </button>
          ))}
        </nav>
        <section className="card settings-content">
          <div className="card-head">
            <div>
              <h3>{tab}</h3>
              <p>
                Configure active {tab.toLowerCase()} available across the
                workspace.
              </p>
            </div>
            <button className="primary" onClick={() => setAdding(true)}>
              <Plus />
              Add new
            </button>
          </div>
          <table>
            <thead>
              <tr>
                <th>Name</th>
                <th>Description</th>
                <th>Status</th>
                <th>Last updated</th>
                <th />
              </tr>
            </thead>
            <tbody>
              {(tab === "Priorities"
                ? catalogs.priorities
                : tab === "Categories"
                  ? catalogs.categories
                  : [
                      { name: "Critical incident SLA" },
                      { name: "Standard support SLA" },
                      { name: "Customer" },
                      { name: "Support Agent" },
                    ]
              ).map((x, i) => (
                <tr>
                  <td>
                    <b>{x.name}</b>
                  </td>
                  <td>
                    {[
                      "Business-critical service impact",
                      "Major feature or workflow affected",
                      "Standard operational request",
                      "General platform access",
                    ][i] || "Workspace configuration"}
                  </td>
                  <td>
                    <Badge value="Active" />
                  </td>
                  <td>18 Aug 2026</td>
                  <td>
                    <button
                      className="icon-btn"
                      title={`Inspect ${x.name}`}
                      onClick={() => setToast(`${x.name} is active`)}
                    >
                      <MoreHorizontal />
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </section>
      </div>
      {adding && (
        <Modal
          title={`Add ${tab.replace(/s$/, "")}`}
          onClose={() => setAdding(false)}
        >
          <form
            className="modal-body"
            onSubmit={(e) => {
              e.preventDefault();
              setAdding(false);
              setToast(`${tab} entry added to the demonstration view`);
            }}
          >
            <label>
              Name
              <input required placeholder="Configuration name" />
            </label>
            <label>
              Description
              <textarea rows="3" placeholder="Describe when this is used" />
            </label>
            <div className="modal-actions">
              <button
                type="button"
                className="ghost"
                onClick={() => setAdding(false)}
              >
                Cancel
              </button>
              <button className="primary">Save</button>
            </div>
          </form>
        </Modal>
      )}
      {toast && <Toast message={toast} onDone={() => setToast("")} />}
    </>
  );
}
function Audit() {
  const exportRows = [
    ["Event", "Actor", "Entity", "IP address"],
    ["UPDATE", "Amina Yusuf", "Client · Acme Finance", "102.89.23.14"],
    ["ASSIGN", "Chidinma Obi", "Ticket · MW-2026-1042", "197.210.71.8"],
    ["LOGIN", "David Eze", "User session", "105.112.44.6"],
    ["CREATE", "Ada Okafor", "Ticket · MW-2026-1042", "154.113.18.2"],
  ];
  return (
    <>
      <div className="page-title">
        <div>
          <span className="eyebrow">Security & compliance</span>
          <h1>Audit log</h1>
          <p>An immutable record of important activity across the workspace.</p>
        </div>
        <button
          className="ghost"
          onClick={() => downloadCsv("audit-log.csv", exportRows)}
        >
          <Download />
          Export
        </button>
      </div>
      <section className="card data-card">
        <div className="toolbar">
          <div className="search">
            <Search />
            <input placeholder="Search actor or entity..." />
          </div>
          <select>
            <option>All actions</option>
            <option>Update</option>
            <option>Login</option>
          </select>
        </div>
        <table>
          <thead>
            <tr>
              <th>Event</th>
              <th>Actor</th>
              <th>Entity</th>
              <th>IP address</th>
              <th>Date & time</th>
            </tr>
          </thead>
          <tbody>
            {[
              [
                "UPDATE",
                "Amina Yusuf",
                "Client · Acme Finance",
                "102.89.23.14",
              ],
              [
                "ASSIGN",
                "Chidinma Obi",
                "Ticket · MW-2026-1042",
                "197.210.71.8",
              ],
              ["LOGIN", "David Eze", "User session", "105.112.44.6"],
              ["CREATE", "Ada Okafor", "Ticket · MW-2026-1042", "154.113.18.2"],
            ].map((r, i) => (
              <tr>
                <td>
                  <Badge value={r[0]} />
                </td>
                <td>
                  <b>{r[1]}</b>
                </td>
                <td>{r[2]}</td>
                <td className="mono">{r[3]}</td>
                <td>22 Aug 2026 · {["18:24", "17:51", "16:08", "08:42"][i]}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </section>
    </>
  );
}
function Empty({ title }) {
  return (
    <div className="empty">
      <Ticket />
      <b>{title}</b>
      <span>Try changing your filters or create a new ticket.</span>
    </div>
  );
}

function App() {
  const [user, setUser] = useState(() => {
      try {
        return JSON.parse(localStorage.getItem("mw_user_v2"));
      } catch {
        return null;
      }
    }),
    [tickets, setTickets] = useState(sampleTickets);
  const nav = useNavigate();
  useEffect(() => {
    if (user) {
      request("/tickets?size=100")
        .then((d) => setTickets(d.content || []))
        .catch(() => {});
    }
  }, [user]);
  const login = (u) => {
    localStorage.removeItem("mw_user");
    localStorage.setItem("mw_user_v2", JSON.stringify(u));
    setUser(u);
    nav("/");
  };
  const logout = () => {
    localStorage.removeItem("mw_user_v2");
    setUser(null);
    nav("/login");
  };
  if (!user)
    return (
      <Routes>
        <Route path="*" element={<Login onLogin={login} />} />
      </Routes>
    );
  const update = (t) =>
    setTickets((x) => x.map((a) => (a.id === t.id ? t : a)));
  return (
    <Shell user={user} onLogout={logout}>
      <Routes>
        <Route
          path="/"
          element={
            <Dashboard
              user={user}
              tickets={tickets}
              onNew={() => nav("/tickets/new")}
            />
          }
        />
        <Route
          path="/tickets"
          element={<Tickets tickets={tickets} user={user} />}
        />
        <Route
          path="/tickets/new"
          element={
            <NewTicket
              user={user}
              onCreated={(t) => setTickets([t, ...tickets])}
            />
          }
        />
        <Route
          path="/tickets/:id"
          element={
            <TicketDetail tickets={tickets} user={user} onUpdate={update} />
          }
        />
        {user.role !== "CUSTOMER" && (
          <Route path="/clients" element={<Clients user={user} />} />
        )}
        {["SUPPORT_MANAGER", "ADMINISTRATOR"].includes(user.role) && (
          <Route path="/team" element={<Team user={user} />} />
        )}
        {user.role === "SUPPORT_MANAGER" && (
          <Route path="/reports" element={<Reports />} />
        )}
        {user.role === "ADMINISTRATOR" && (
          <Route path="/settings" element={<SettingsPage />} />
        )}
        {user.role === "ADMINISTRATOR" && (
          <Route path="/audit" element={<Audit />} />
        )}
        <Route path="*" element={<Navigate to="/" />} />
      </Routes>
    </Shell>
  );
}
createRoot(document.getElementById("root")).render(
  <BrowserRouter>
    <App />
  </BrowserRouter>,
);
