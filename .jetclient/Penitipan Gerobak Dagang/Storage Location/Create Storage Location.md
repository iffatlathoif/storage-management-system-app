```toml
name = 'Create Storage Location'
description = '/api/v1/storage-locations'
method = 'POST'
url = 'http://localhost:8080/api/v1/storage-locations'
sortWeight = 1000000
id = '29d0d294-0336-4d0c-ad05-f1e0e312202e'

[body]
type = 'JSON'
raw = '''
{
    "name": "st1",
    "capacity": 5,
    "openTime": "02:00",
    "closeTime": "03:00"
}'''
```
