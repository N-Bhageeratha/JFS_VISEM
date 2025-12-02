// Auto-calculate total fee
let subjects = document.querySelectorAll(".subject");
let totalBox = document.getElementById("total");

subjects.forEach(item => {
    item.addEventListener("change", () => {
        let total = 0;

        subjects.forEach(sub => {
            if (sub.checked) {
                total += parseInt(sub.value);
            }
        });

        totalBox.innerText = "₹" + total;
    });
});

// Optional: form submit
document.getElementById("regForm").addEventListener("submit", function(e){
    e.preventDefault();
      e.preventDefault();

    let selectedSubjects = [];
    let totalFee = 0;

    subjects.forEach(sub => {
        if (sub.checked) {

            // Get subject name from the label text
            let subjectName = sub.parentElement.innerText.trim();
            selectedSubjects.push(subjectName);

            totalFee += parseInt(sub.value);
        }
    });

    if (selectedSubjects.length === 0) {
        alert("Please select at least one subject.");
        return;
    }

    let studentName = document.getElementById("name").value;

    // Display results on the page
    document.getElementById("resultName").innerText = studentName;
    
    let subjectsList = document.getElementById("resultSubjects");
    subjectsList.innerHTML = "";
    selectedSubjects.forEach(subject => {
        let li = document.createElement("li");
        li.innerText = subject;
        subjectsList.appendChild(li);
    });
    
    document.getElementById("resultFee").innerText = "₹" + totalFee;
    document.getElementById("result").style.display = "block";
});
