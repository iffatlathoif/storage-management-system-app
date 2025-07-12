```toml
name = 'Complete Payment'
description = '/api/v1/payments/storage-transaction/1145b21e-795e-4427-9bbd-a70faf8891cf/pay'
method = 'PUT'
url = 'http://localhost:8080/api/v1/payments/storage-transaction/1145b21e-795e-4427-9bbd-a70faf8891cf/pay'
sortWeight = 1000000
id = '9351481a-7eae-45da-beef-085ad4f66de8'

[body]
type = 'JSON'
raw = '''
{
    "paymentMethod": "CASH"
}'''
```
