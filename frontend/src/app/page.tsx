import Link from "next/link";

const services = [
  "Plumbing",
  "Electrical",
  "Deep Cleaning",
  "Painting",
  "Emergency Repair",
  "Home Setup",
];

export default function Home() {
  return (
    <div className="relative min-h-screen overflow-hidden bg-shell text-ink">
      <div className="aurora aurora-one" />
      <div className="aurora aurora-two" />

      <main className="mx-auto flex w-full max-w-6xl flex-col gap-16 px-6 py-10 md:px-10 md:py-14">
        <section className="grid gap-8 lg:grid-cols-[1.2fr_0.8fr] lg:items-center">
          <div className="stagger-up space-y-5">
            <p className="inline-flex rounded-full border border-ink/15 bg-white/60 px-4 py-1 text-xs font-semibold tracking-[0.2em] uppercase">
              Trusted Home Services
            </p>
            <h1 className="text-4xl leading-tight font-semibold md:text-6xl">
              A modern way to book
              <span className="text-accent"> verified professionals</span>
            </h1>
            <p className="max-w-2xl text-base text-ink/70 md:text-lg">
              Luma combines fast booking, transparent status tracking, and local experts. Browse service stories in our blog and book support in minutes.
            </p>
            <div className="flex flex-wrap gap-3">
              <Link href="/portal" className="cta inline-flex items-center justify-center px-6">
                Open Client Portal
              </Link>
              <Link href="/about" className="pill-link">
                Learn About Us
              </Link>
            </div>
          </div>

          <div className="stagger-up flex items-center justify-center">
            <div className="auth-rings">
              <div className="auth-circle circle-login">
                <h3>Login</h3>
                <p>Already registered?</p>
                <button className="ring-action">Sign In</button>
              </div>
              <div className="auth-circle circle-register">
                <h3>Register</h3>
                <p>Create your account</p>
                <button className="ring-action">Join Now</button>
              </div>
            </div>
          </div>
        </section>

        <section className="panel stagger-up">
          <h2 className="text-2xl font-semibold">What We Handle</h2>
          <div className="mt-5 grid gap-3 sm:grid-cols-2 md:grid-cols-3">
            {services.map((service) => (
              <article key={service} className="service-card">
                <p className="font-semibold">{service}</p>
                <p className="mt-1 text-sm text-ink/65">Fast assignment and real-time booking status updates.</p>
              </article>
            ))}
          </div>
        </section>
      </main>
    </div>
  );
}
