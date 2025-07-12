```toml
name = 'Create Storage Transaction'
description = '/api/v1/storage-transactions'
method = 'POST'
url = 'http://localhost:8080/api/v1/storage-transactions'
sortWeight = 1000000
id = '0567cc04-f69f-4eba-b648-4050a73b706d'

[body]
type = 'JSON'
raw = '''
{
    "stallId": "8b78ea24-aac4-4ded-bd6f-517385355878",
    "storageLocationId": "810ee708-b428-4463-916f-39c24f87ae94",
    "startDate": "2020-10-10",
    "endDate": "2020-11-10",
    "paymentMethod": "CASH"
}'''
```
