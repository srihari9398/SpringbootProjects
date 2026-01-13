// subtle button ripple
document.querySelectorAll('.btn').forEach(b=>{
b.addEventListener('click',e=>{
b.classList.add('pulse');setTimeout(()=>b.classList.remove('pulse'),200);
})
});

// ================== LIKE FEATURE ==================

function toggleLike(button) {

    const postId = button.getAttribute("data-post-id");

    fetch("/likes/toggle/" + postId, {
        method: "POST"
    })
    .then(response => response.text())
    .then(count => {

        if (count == -1) {
            alert("Please login to like");
            return;
        }

        document.getElementById(
            "like-count-" + postId
        ).innerText = count;

        button.classList.toggle("liked");
    });
}

function toggleBookmark(button) {

    const postId = button.getAttribute("data-post-id");

    fetch("/bookmarks/toggle/" + postId, {
        method: "POST"
    })
    .then(response => response.text())
    .then(result => {

        if (result === "LOGIN_REQUIRED") {
            alert("Please login to save post");
            return;
        }

        button.classList.toggle("saved");

        if (result === "SAVED") {
            button.innerText = "🔖 Saved";
        } else {
            button.innerText = "🔖 Bookmark";
        }
    });
}

