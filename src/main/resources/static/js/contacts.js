console.log("Contacts.js");
 const baseURL = "http://localhost:8081";
const viewContactModal = document.getElementById("view_contact_modal");

// options with default values
const options = {
  placement: "bottom-right",
  backdrop: "dynamic",
  backdropClasses: "bg-gray-900/50 dark:bg-gray-900/80 fixed inset-0 z-40",
  closable: true,
  onHide: () => {
    console.log("modal is hidden");
  },
  onShow: () => {
    console.log("modal is shown");
    setTimeout(() => {
      viewContactModal.classList.add("scale-100");
    }, 50);
  },
  onToggle: () => {
    console.log("modal has been toggled");
  },
};

// instance options object
const instanceOptions = {
  id: "view_contact_modal",
  override: true,
};

const contactModal = new Modal(viewContactModal, options, instanceOptions);

function openContactModal() {
  contactModal.show();
}

function closeContactModal() {
  document.activeElement.blur();
  contactModal.hide();
}

async function loadContactdata(id) {
  //function call to load data
  console.log(id);
  try {
    const data = await (await fetch(`http://localhost:8081/api/contacts/${id}`)).json();
    console.log(data);
    console.log(data.name);
    document.querySelector("#contact_name").innerHTML = data.name;
    document.querySelector("#contact_email").innerHTML = data.email;
    document.querySelector("#contact_address").innerHTML = data.address;
    document.querySelector("#contact_phone").innerHTML = data.phoneNumber;
    document.querySelector("#contact_about").innerHTML = data.description;

      // Default image handling

      const contactImage = document.querySelector("#contact_image");

      if (contactImage) {
          contactImage.src = data.picture || "/images/defaultimage.png";
          contactImage.onerror = function () {
              this.src = "/images/defaultimage.png";
          };
      }

    const contactFavorite = document.querySelector("#contact_favorite");
    if (data.favorite) {
      contactFavorite.innerHTML =
        "<i class='fas fa-star text-yellow-400'></i><i class='fas fa-star text-yellow-400'></i><i class='fas fa-star text-yellow-400'></i><i class='fas fa-star text-yellow-400'></i><i class='fas fa-star text-yellow-400'></i>";
    } else {
      contactFavorite.innerHTML = "Not Favorite Contact";
    }

    document.querySelector("#contact_website").href = data.websiteLink;
    document.querySelector("#contact_website").innerHTML = data.websiteLink;
    document.querySelector("#contact_linkedIn").href = data.linkedInLink;
    document.querySelector("#contact_linkedIn").innerHTML = data.linkedInLink;
    openContactModal();
  } catch (error) {
    console.log("Error: ", error);
  }
}

// delete contact
async function deleteContact(id) {
  Swal.fire({
    title: "Do you want to delete the contact?",
    icon: "warning",
    showCancelButton: true,
    confirmButtonText: "Delete",
    cancelButtonText: "Cancel",
    
    // 1. Styling ko 'false' karein taaki hum apni Tailwind classes use kar sakein
    buttonsStyling: false,
    
    // 2. Direct Tailwind classes apply karein (Hamesha dikhengi)
    customClass: {
      confirmButton: "bg-red-600 px-5 py-2 text-white rounded shadow-sm mx-3",
      cancelButton: "bg-gray-500 px-5 py-2 text-white rounded shadow-sm mx-3"
    }
  }).then((result) => {
    if (result.isConfirmed) {
      const url = "http://localhost:8081/user/contacts/delete/" + id;
      window.location.replace(url);
    }
  });
}

document.addEventListener("DOMContentLoaded", function () {
  const searchInput = document.getElementById("searchInput");
  const searchField = document.getElementById("searchField");
  const searchButton = document.getElementById("searchButton");

  function toggleSearchButton() {
      const hasText = searchInput.value.trim() !== "";
      const hasField = searchField.value.trim() !== "";

      // Button enable tabhi hoga jab field select ho
      // aur input me text ho
      searchButton.disabled = !(hasText && hasField);
  }

  searchInput.addEventListener("input", toggleSearchButton);
  searchField.addEventListener("change", toggleSearchButton);

  // Page load ke time check
  toggleSearchButton();
});