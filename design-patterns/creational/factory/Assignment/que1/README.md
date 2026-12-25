You're building a notification system. There are three types:
1. EmailNotification , 
2. SMSNotification ,
3. PushNotification

All of them implement a Notification interface with a `send()` method.
Write a `NotificationFactory` class with static method `createNotification(String type)` that returns the correct object.

What happens if an invalid type is passed?