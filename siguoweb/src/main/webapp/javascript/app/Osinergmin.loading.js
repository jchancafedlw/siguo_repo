var overlayDiv = '.overlayNormal';

$(document).ready(function() {
    if (detectedBrowser === 'MS Internet Explorer') {
        overlayDiv = '.overlayIE';
    }
});