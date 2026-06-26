# Local Run Steps

## 1. Start infrastructure

```bash
docker compose up -d
```

## 2. Start services in this order

1. customer-service
2. premium-service
3. policy-service
4. notification-service
5. audit-service
6. claim-service
7. document-service

## 3. Test flow

1. Create customer.
2. Create policy.
3. Register claim.
4. Upload document metadata.
5. Approve or reject claim.
6. Check Notification Service console for RabbitMQ messages.
7. Check Audit Service `/audit` endpoint for audit logs.
