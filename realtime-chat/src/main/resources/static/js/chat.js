let stompClient = null;

function connect() {
    const socket = new SockJS('/ws');
    stompClient = Stomp.over(socket);

    stompClient.connect({}, function () {
        document.getElementById("status").innerText = "Connected";

        stompClient.subscribe('/topic/public', function (message) {
            const msg = JSON.parse(message.body);
            displayMessage(msg.sender, msg.content);
        });

    }, function (error) {
        console.error(error);
        document.getElementById("status").innerText = "Connection Failed";
    });
}

function sendMessage() {
    const sender = document.getElementById("sender").value.trim();
    const content = document.getElementById("content").value.trim();

    if (!sender || !content) {
        alert("Please enter both name and message");
        return;
    }

    if (!stompClient || !stompClient.connected) {
        alert("Not connected to server");
        return;
    }

    stompClient.send("/app/send", {}, JSON.stringify({
        sender: sender,
        content: content
    }));

    document.getElementById("content").value = "";
}

function displayMessage(sender, content) {
    const chatBox = document.getElementById("chatBox");

    const messageDiv = document.createElement("div");
    messageDiv.className = "message";
    messageDiv.innerHTML = "<span class='sender'>" + sender + ":</span> " + content;

    chatBox.appendChild(messageDiv);
    chatBox.scrollTop = chatBox.scrollHeight;
}

// Wait for DOM to fully load
document.addEventListener("DOMContentLoaded", function () {

    document.getElementById("sendBtn").addEventListener("click", sendMessage);

    document.getElementById("content").addEventListener("keypress", function (event) {
        if (event.key === "Enter") {
            sendMessage();
        }
    });

    connect();
});
