/*function loadLogin() {
  const xhttp = new XMLHttpRequest();
  xhttp.onload = function() {
    document.getElementById("headerDetails").innerHTML = this.responseText;
    }
  xhttp.open("GET", "/customer-management/customerpage.xhtml", true);
  xhttp.send();
}*/
console.log("✅ LoginJS.js loaded successfully!");
alert("JavaScript file is running!");
// Uses DOM-manipulation to create elements and attach them to a div
const loginForm = document.getElementById("logindiv");
const lname = document.createElement("p");
const pw = document.createElement("p");
const submit = document.createElement("button");

const nameInput = document.createElement("input");
nameInput.type = "text";
nameInput.placeholder = "Enter your name";
const pwInput = document.createElement("input");
pwInput.type = "password";
pwInput.placeholder = "Enter your password";

lname.textContent = 'Name:';
pw.textContent = 'Password:';
submit.textContent = 'Login';
submit.type = "button";

lname.appendChild(nameInput);
pw.appendChild(pwInput);
loginForm.appendChild(lname);
loginForm.appendChild(pw);
loginForm.appendChild(submit);

submit.addEventListener("click", () => {
  alert(`Name: ${nameInput.value}\nPassword: ${pwInput.value}`);
});

function handleEnter(event) {
	if (event.key === "Enter") {
		event.preventDefault();
		submitLoginData();
	  }
}

function submitLoginData() {
	console.log("🟢 Fetch function triggered!");

  const data = {
    username: nameInput.value,
    password: pwInput.value
  };

  // Send data to the server
  fetch('/customer-management/rest/login', {
    method: 'POST',
	credentials: "include",
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(data)
  })
  .then(response => {
    if (!response.ok) {
      throw new Error('Network response was not ok');
    }
    return response.json(); // or .text() if server sends text
  })
  .then(result => {
    // ✅ Display success message
    const msg = document.createElement('p');
    msg.textContent = '✅ Data submitted successfully!';
    document.body.appendChild(msg);
    console.log('Server response:', result);
	window.location.href = '/customer-management/customerpage.xhtml';
  })
  .catch(error => {
    // ❌ Handle errors
    const msg = document.createElement('p');
    msg.textContent = '❌ Error submitting data: ' + error.message;
    msg.style.color = 'red';
    document.body.appendChild(msg);
  });
}

submit.addEventListener('click', submitLoginData);
pwInput.addEventListener("keydown", handleEnter);
nameInput.addEventListener("keydown", handleEnter);