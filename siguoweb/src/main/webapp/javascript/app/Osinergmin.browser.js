var detectedBrowser;
var detectedBrowserVersion;

if (navigator.userAgent.search("MSIE") >= 0){
    detectedBrowser = 'MS Internet Explorer';
    var position = navigator.userAgent.search("MSIE") + 5;
    var end = navigator.userAgent.search("; Windows");
    detectedBrowserVersion = navigator.userAgent.substring(position,end);
} else if (navigator.userAgent.search("Chrome") >= 0) {
    detectedBrowser = 'Google Chrome';
    var position = navigator.userAgent.search("Chrome") + 7;
    var end = navigator.userAgent.search(" Safari");
    detectedBrowserVersion = navigator.userAgent.substring(position,end);
} else if (navigator.userAgent.search("Firefox") >= 0) {
    detectedBrowser = 'Mozilla Firefox';
    var position = navigator.userAgent.search("Firefox") + 8;
    detectedBrowserVersion = navigator.userAgent.substring(position);
} else if (navigator.userAgent.search("Safari") >= 0 && navigator.userAgent.search("Chrome") < 0) {
    detectedBrowser = 'Apple Safari';
    var position = navigator.userAgent.search("Version") + 8;
    var end = navigator.userAgent.search(" Safari");
    detectedBrowserVersion = navigator.userAgent.substring(position,end);
} else if (navigator.userAgent.search("Opera") >= 0) {
    detectedBrowser = 'Opera';
    var position = navigator.userAgent.search("Version") + 8;
    detectedBrowserVersion = navigator.userAgent.substring(position);
} else {
    detectedBrowser = 'Other';
    detectedBrowserVersion = 'Unknown';
}