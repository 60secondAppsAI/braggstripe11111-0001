import http from "../http-common"; 

class TaxRateService {
  getAllTaxRates(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/taxRate/taxRates`, searchDTO);
  }
 

  get(taxRateId) {
    return this.getRequest(`/taxRate/${taxRateId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/taxRate?field=${matchData}`, null);
  }

  addTaxRate(data) {
    return http.post("/taxRate/addTaxRate", data);
  }

  update(data) {
  	return http.post("/taxRate/updateTaxRate", data);
  }
  
  uploadImage(data,taxRateId) {
  	return http.postForm("/taxRate/uploadImage/"+taxRateId, data);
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

export default new TaxRateService();
