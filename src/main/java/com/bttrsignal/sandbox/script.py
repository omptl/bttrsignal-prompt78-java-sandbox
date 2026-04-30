"""Migration helper for the Java sandbox."""

def normalize_email(email: str) -> str:
    return email.strip().lower()


class EmailValidator:
    def __init__(self, banned_domains: list[str]):
        self.banned_domains = set(banned_domains)

    def validate(self, email: str) -> bool:
        if "@" not in email:
            return False
        domain = email.split("@", 1)[1]
        return domain not in self.banned_domains
