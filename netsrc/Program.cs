
using System.Net;
using System.Net.Security;
using System.Security.Authentication;
using System.Net.Http;

var endpoints = new[]
{
    new { Name = "TPM AGY API UAT", Url = "https://tpmuat.tuneprotect.com/AGYAPI/epolicy_ws.asmx" },
    new { Name = "BEECEPTOR SOAP", Url = "https://soap-service-free.mock.beeceptor.com/CountryInfoService?WSDL" },
    new { Name = "TPM UAT B2C", Url = "https://tpmuat.tuneprotect.com/B2C/epolicy_ws.asmx" },
    new { Name = "TPM LIVE B2C", Url = "https://tpmlive.tuneprotect.com/B2C/epolicy_ws.asmx" },
    new { Name = "UAT SHOP API", Url = "https://uat-shop.tuneprotect.com/ecapi/api/v1/lookup/airportLounges" }
};

var intervalSeconds = int.TryParse(
    Environment.GetEnvironmentVariable("INTERVAL_SECONDS"),
    out var value)
    ? value
    : 60;

Console.WriteLine("HTTPS Connectivity Monitor Started");
Console.WriteLine($".NET Version : {Environment.Version}");
Console.WriteLine($"Interval     : {intervalSeconds} seconds");

var handler = new HttpClientHandler
{
    SslProtocols = SslProtocols.Tls12 | SslProtocols.Tls13
};

var client = new HttpClient(handler)
{
    Timeout = TimeSpan.FromSeconds(10),
};

while (true)
{
    Console.WriteLine();
    Console.WriteLine("====================================================");
    Console.WriteLine($"START TEST CYCLE : {DateTime.UtcNow:yyyy-MM-dd HH:mm:ss} UTC");
    Console.WriteLine("====================================================");

    foreach (var endpoint in endpoints)
    {
        await TestEndpoint(endpoint.Name, endpoint.Url, client);
    }




    Console.WriteLine("====================================================");
    Console.WriteLine($"Sleeping for {intervalSeconds} seconds");
    Console.WriteLine("====================================================");

    await Task.Delay(TimeSpan.FromSeconds(intervalSeconds));
}

static async Task TestEndpoint(
    string testName,
    string url,
    HttpClient client)
{
    try
    {
        Console.WriteLine("--------------------------------------------");
        Console.WriteLine($"TEST : {testName}");
        Console.WriteLine("--------------------------------------------");

        var start = DateTime.UtcNow;

        using var request = new HttpRequestMessage(
            HttpMethod.Get,
            url);

        using var response = await client.SendAsync(request);

        var elapsed = (DateTime.UtcNow - start).TotalMilliseconds;

        Console.WriteLine($"STATUS       : SUCCESS");
        Console.WriteLine($"URL          : {url}");
        Console.WriteLine($"HTTP CODE    : {(int)response.StatusCode}");
        Console.WriteLine($"REASON       : {response.ReasonPhrase}");
        Console.WriteLine($"DURATION MS  : {elapsed:N0}");
    }
    catch (Exception ex)
    {
        Console.WriteLine($"STATUS       : FAILED");
        Console.WriteLine($"URL          : {url}");
        Console.WriteLine($"ERROR TYPE   : {ex.GetType().FullName}");
        Console.WriteLine($"ERROR MSG    : {ex.Message}");

        var cause = ex.InnerException;

        while (cause != null)
        {
            Console.WriteLine($"CAUSE TYPE   : {cause.GetType().FullName}");
            Console.WriteLine($"CAUSE MSG    : {cause.Message}");
            cause = cause.InnerException;
        }
    }
}
