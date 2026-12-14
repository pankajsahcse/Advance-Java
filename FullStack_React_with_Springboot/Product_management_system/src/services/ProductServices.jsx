import axios from "axios";
const BASE_URL = "http://localhost:9090/product";

class ProductServices {
    // constructor() {
    //     this.carr = [{ cid: 1000, cname: 'Java', duration: 100, capacity: 200 },
    //     { cid: 1001, cname: 'Python', duration: 80, capacity: 250 },
    //     { cid: 1002, cname: "perl", duration: 78, capacity: 200 }]
    // }

    // getAllCourses(){
    //   return  this.carr;
    // }

    // addCourse(course){
    //     this.carr.push(course);
    // }

    // updateCourse(course){
    //     // First find the product which are exist or not with associated Id
    //     var pos = this.carr.findIndex((c) => c.cid === course.cid);
    //     if(pos != -1){
    //         // Replace the course at pos and 1 data with course data
    //         this.carr.splice(pos,1,course);
    //     }
    // }

    // removeProduct(cid){
    //      var pos = this.carr.findIndex((c) => c.cid === cid);
    //      if(pos != -1){
    //         this.carr.splice(pos,1);
    //      }
    // }


    getAllProducts() {
        return axios.get(`${BASE_URL}/getproducts`);
    }

    removeProduct(pid) {
        return axios.delete(`${BASE_URL}/delete/${pid}`)
    }

    addProduct(product) {
        return axios.post(`${BASE_URL}/addproduct`, product);
    }

    updateProduct(product) {
        return axios.put(`${BASE_URL}/updateproducts/${product.pid}`,product);
    }

}

export default new ProductServices()