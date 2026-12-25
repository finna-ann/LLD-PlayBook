You have a `CompressionFactory` that creates `ZIPCompressor`, `RARCompressor`, and `GZIPCompressor`. 
A developer suggests registering compressors dynamically at runtime so new types can be added without touching the factory class.

Implement this self-registering factory using a Map<String, Supplier<Compressor>> where each compressor registers itself using a static block. Then explain: does this fully solve the OCP problem of Simple Factory? Why or why not?


### Answer -
Self-registering static blocks sound elegant, but they need a trigger. Better method is to club them together in `CompressorRegistry`.
The static block line won't execute if nothing references it , thus, it breaks the whole OCP model as at the end , you would have to modify the code in `CompressorRegistry` to reference it.

Another method is to use `ServiceLoader` which involves creating a .config file and picking type from that file. Adding new type involves writing to .config rather than modifying code.
