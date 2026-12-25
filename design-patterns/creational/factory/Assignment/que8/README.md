An e-commerce platform uses Abstract Factory to support two payment ecosystems: `StripeEcosystem` (creates `StripePaymentProcessor` + `StripeInvoice`) and `PayPalEcosystem` (creates `PayPalPaymentProcessor` + `PayPalInvoice`).

Mid-development, a requirement is added: each ecosystem must also produce a `RefundHandler`. What changes are needed across the entire pattern? Why does Abstract Factory make this kind of extension costly?


### Answer -

Abstract Factory is closed for product extension, open for ecosystem extension. It's the exact inverse of what you need here:
CHEAP  — adding a new ecosystem (e.g. RazorpayEcosystem)
COSTLY — adding a new product to the family (e.g. RefundHandler)

This is the fundamental tradeoff baked into the pattern. The interface acts as a contract for the whole family — change the contract, everyone must comply.
