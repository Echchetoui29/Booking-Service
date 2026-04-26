export default function ContactPage() {
  return (
    <main className="mx-auto w-full max-w-6xl px-6 py-10 md:px-10 md:py-14">
      <section className="panel stagger-up">
        <p className="inline-flex rounded-full border border-ink/15 bg-white/60 px-4 py-1 text-xs font-semibold tracking-[0.2em] uppercase">
          Contact Us
        </p>
        <h1 className="mt-4 text-4xl font-semibold md:text-5xl">Let us know how we can help</h1>
        <p className="mt-4 text-ink/70">Send your request and our team will get back quickly with clear next steps.</p>

        <form className="mt-6 grid gap-4 md:grid-cols-2">
          <label className="field-wrap">
            Full Name
            <input className="field" placeholder="Jane Doe" />
          </label>
          <label className="field-wrap">
            Email
            <input className="field" type="email" placeholder="jane@example.com" />
          </label>
          <label className="field-wrap md:col-span-2">
            Subject
            <input className="field" placeholder="Need urgent plumbing support" />
          </label>
          <label className="field-wrap md:col-span-2">
            Message
            <textarea className="field min-h-28" placeholder="Tell us about your request..." />
          </label>
          <button type="button" className="cta md:col-span-2 md:w-fit">Send Message</button>
        </form>
      </section>
    </main>
  );
}
