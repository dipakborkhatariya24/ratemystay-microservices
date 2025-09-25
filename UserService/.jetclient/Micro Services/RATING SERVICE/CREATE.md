```toml
name = 'CREATE'
method = 'POST'
url = 'http://localhost:8083/ratings'
sortWeight = 1000000
id = 'cb5a72c8-4bf1-4d49-a448-8c002c3746a1'

[body]
type = 'JSON'
raw = '''
{
  "rating":8,
  "feadback": "this hotel is very good baz there service provider is very cute and carying.",
  "userId": "6bfa2a31-0c56-4abe-b915-b04b9349d95a",
  "hotelId": "93040c96-de73-4e69-a76b-e37a3b9542ea"
}'''
```
