(function () {
    var role = document.getElementById("userType");
    var studentFields = document.getElementById("studentFields");
    var staffFields = document.getElementById("staffFields");
    var studentInputs = studentFields.querySelectorAll("input");
    var staffInputs = staffFields.querySelectorAll("input");

    function setRequired(inputs, required) {
        for (var i = 0; i < inputs.length; i++) {
            inputs[i].required = required;
        }
    }

    function updateFields() {
        var value = role.value;
        studentFields.classList.toggle("hidden", value !== "STUDENT");
        staffFields.classList.toggle("hidden", value !== "STAFF");
        setRequired(studentInputs, value === "STUDENT");
        setRequired(staffInputs, value === "STAFF");
    }

    role.addEventListener("change", updateFields);
    updateFields();
}());
