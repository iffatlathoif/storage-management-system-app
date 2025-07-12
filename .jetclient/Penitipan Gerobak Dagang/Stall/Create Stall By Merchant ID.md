```toml
name = 'Create Stall By Merchant ID'
description = '/api/v1/merchants/8725b363-e8f3-4b7a-b7ae-7394d3175bc8/stalls'
method = 'POST'
url = 'http://localhost:8080/api/v1/merchants/8725b363-e8f3-4b7a-b7ae-7394d3175bc8/stalls'
sortWeight = 1000000
id = '79a9f912-00b5-4fb7-b120-3c6f1648ecc6'

[body]
type = 'JSON'
raw = '''
{
    "name":"stall D",
    "size":"LARGE"    
}'''
```
