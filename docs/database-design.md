# Database Design

Primary entities:

- users
- courses
- applications
- documents
- merit_entries
- payments
- admission_letters
- waitlist_entries
- scholarships
- application_scholarships
- application_notes
- notifications
- status_history
- seat_allocations

Key relationships use JPA foreign keys. Application numbers and email addresses are unique. Seat allocation and merit entries use transactional application logic and unique constraints.
