const gifts = [
  {
    id: "G001",
    name: "Customized Photo Mug",
    price: 1500,
    imageUrl: "assets/images/gifts/photo-mug.jpg"
  },
  {
    id: "G002",
    name: "Teddy Bear with Name",
    price: 2000,
    imageUrl: "assets/images/gifts/teddy-bear.jpg"
  }
];

const gallery = document.getElementById("gallery");

gifts.forEach(gift => {
  const card = document.createElement("div");
  card.classList.add("gift-card");

  card.innerHTML = `
    <img src="${gift.imageUrl}" class="gift-img" alt="${gift.name}">
    <h3>${gift.name}</h3>
    <p class="price">Rs. ${gift.price}</p>
  `;

  gallery.appendChild(card);
});
/**

async function loadGifts() {
    try {
        const response = await fetch("http://localhost:8080/api/gifts");
        const gifts = await response.json();

        const container = document.getElementById("giftContainer");
        container.innerHTML = "";

        gifts.forEach(g => {
            container.innerHTML += `
                <div class="gift-card">
                    <img src="${g.imageUrl}" class="gift-img" alt="gift">
                    <h3>${g.name}</h3>
                    <p class="price">Rs. ${g.price}</p>
                    <button onclick="viewGift('${g.id}')">View Details</button>
                </div>
            `;
        });
    } catch (error) {
        console.log("Error loading gifts: ", error);
    }
}

function goToRecommend() {
    window.location.href = "form.html"; // your recommendation form page
}

function viewGift(id) {
    window.location.href = `details.html?id=${id}`; // we create this later
}

loadGifts();*/
