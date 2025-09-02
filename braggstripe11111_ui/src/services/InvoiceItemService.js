import http from "../http-common"; 

class InvoiceItemService {
  getAllInvoiceItems(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/invoiceItem/invoiceItems`, searchDTO);
  }
 

  get(invoiceItemId) {
    return this.getRequest(`/invoiceItem/${invoiceItemId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/invoiceItem?field=${matchData}`, null);
  }

  addInvoiceItem(data) {
    return http.post("/invoiceItem/addInvoiceItem", data);
  }

  update(data) {
  	return http.post("/invoiceItem/updateInvoiceItem", data);
  }
  
  uploadImage(data,invoiceItemId) {
  	return http.postForm("/invoiceItem/uploadImage/"+invoiceItemId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new InvoiceItemService();
