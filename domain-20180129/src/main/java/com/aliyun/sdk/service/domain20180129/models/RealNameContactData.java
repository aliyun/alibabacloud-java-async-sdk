// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.domain20180129.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link RealNameContactData} extends {@link TeaModel}
 *
 * <p>RealNameContactData</p>
 */
public class RealNameContactData extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Contactor")
    @com.aliyun.core.annotation.Validation(required = true)
    private Contactor contactor;

    @com.aliyun.core.annotation.NameInMap("Key")
    @com.aliyun.core.annotation.Validation(required = true)
    private String key;

    @com.aliyun.core.annotation.NameInMap("ProductContacts")
    private java.util.List<ProductContacts> productContacts;

    @com.aliyun.core.annotation.NameInMap("RealNameCredentials")
    private java.util.List<RealNameCredentials> realNameCredentials;

    @com.aliyun.core.annotation.NameInMap("RealNameEvidence")
    private RealNameEvidence realNameEvidence;

    private RealNameContactData(Builder builder) {
        this.contactor = builder.contactor;
        this.key = builder.key;
        this.productContacts = builder.productContacts;
        this.realNameCredentials = builder.realNameCredentials;
        this.realNameEvidence = builder.realNameEvidence;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RealNameContactData create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return contactor
     */
    public Contactor getContactor() {
        return this.contactor;
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return productContacts
     */
    public java.util.List<ProductContacts> getProductContacts() {
        return this.productContacts;
    }

    /**
     * @return realNameCredentials
     */
    public java.util.List<RealNameCredentials> getRealNameCredentials() {
        return this.realNameCredentials;
    }

    /**
     * @return realNameEvidence
     */
    public RealNameEvidence getRealNameEvidence() {
        return this.realNameEvidence;
    }

    public static final class Builder {
        private Contactor contactor; 
        private String key; 
        private java.util.List<ProductContacts> productContacts; 
        private java.util.List<RealNameCredentials> realNameCredentials; 
        private RealNameEvidence realNameEvidence; 

        private Builder() {
        } 

        private Builder(RealNameContactData model) {
            this.contactor = model.contactor;
            this.key = model.key;
            this.productContacts = model.productContacts;
            this.realNameCredentials = model.realNameCredentials;
            this.realNameEvidence = model.realNameEvidence;
        } 

        /**
         * <p>The registrant and contact information, including names or organization names in Chinese and English, as well as telephone and fax numbers.</p>
         * <p>This parameter is required.</p>
         */
        public Builder contactor(Contactor contactor) {
            this.contactor = contactor;
            return this;
        }

        /**
         * <p>The unique non-empty alias for the information within the current request, which is referenced by ContactInfoKey in the domain name details.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>contact-1</p>
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * <p>The additional information provided by full suffix and optional target product. This parameter is optional if not needed.</p>
         */
        public Builder productContacts(java.util.List<ProductContacts> productContacts) {
            this.productContacts = productContacts;
            return this;
        }

        /**
         * <p>The existing set of real-name certificates for the contact.</p>
         */
        public Builder realNameCredentials(java.util.List<RealNameCredentials> realNameCredentials) {
            this.realNameCredentials = realNameCredentials;
            return this;
        }

        /**
         * <p>The existing real-name verification results of the contact. A single audit artifact comes from the same applicable successful result.</p>
         */
        public Builder realNameEvidence(RealNameEvidence realNameEvidence) {
            this.realNameEvidence = realNameEvidence;
            return this;
        }

        public RealNameContactData build() {
            return new RealNameContactData(this);
        } 

    } 

    /**
     * 
     * {@link RealNameContactData} extends {@link TeaModel}
     *
     * <p>RealNameContactData</p>
     */
    public static class Contactor extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("City")
        private String city;

        @com.aliyun.core.annotation.NameInMap("CompanyPinyin")
        private String companyPinyin;

        @com.aliyun.core.annotation.NameInMap("CompanySuoxie")
        private String companySuoxie;

        @com.aliyun.core.annotation.NameInMap("CompanyType")
        private String companyType;

        @com.aliyun.core.annotation.NameInMap("Country")
        private String country;

        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("FaxArea")
        private String faxArea;

        @com.aliyun.core.annotation.NameInMap("FaxExt")
        private String faxExt;

        @com.aliyun.core.annotation.NameInMap("FaxNumber")
        private String faxNumber;

        @com.aliyun.core.annotation.NameInMap("FaxZone")
        private String faxZone;

        @com.aliyun.core.annotation.NameInMap("FirstName")
        private String firstName;

        @com.aliyun.core.annotation.NameInMap("LastName")
        private String lastName;

        @com.aliyun.core.annotation.NameInMap("Leader")
        private String leader;

        @com.aliyun.core.annotation.NameInMap("Mobile")
        private String mobile;

        @com.aliyun.core.annotation.NameInMap("PostalCode")
        private String postalCode;

        @com.aliyun.core.annotation.NameInMap("Province")
        private String province;

        @com.aliyun.core.annotation.NameInMap("Purpose")
        private String purpose;

        @com.aliyun.core.annotation.NameInMap("RegistrantOrganization")
        private String registrantOrganization;

        @com.aliyun.core.annotation.NameInMap("RegistrantType")
        private String registrantType;

        @com.aliyun.core.annotation.NameInMap("TelArea")
        private String telArea;

        @com.aliyun.core.annotation.NameInMap("TelExt")
        private String telExt;

        @com.aliyun.core.annotation.NameInMap("TelZone")
        private String telZone;

        @com.aliyun.core.annotation.NameInMap("Telephone")
        private String telephone;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        @com.aliyun.core.annotation.NameInMap("ZhAddress")
        private String zhAddress;

        @com.aliyun.core.annotation.NameInMap("ZhCity")
        private String zhCity;

        @com.aliyun.core.annotation.NameInMap("ZhProvince")
        private String zhProvince;

        @com.aliyun.core.annotation.NameInMap("ZhRegistrantName")
        private String zhRegistrantName;

        @com.aliyun.core.annotation.NameInMap("ZhRegistrantOrganization")
        private String zhRegistrantOrganization;

        private Contactor(Builder builder) {
            this.address = builder.address;
            this.city = builder.city;
            this.companyPinyin = builder.companyPinyin;
            this.companySuoxie = builder.companySuoxie;
            this.companyType = builder.companyType;
            this.country = builder.country;
            this.email = builder.email;
            this.faxArea = builder.faxArea;
            this.faxExt = builder.faxExt;
            this.faxNumber = builder.faxNumber;
            this.faxZone = builder.faxZone;
            this.firstName = builder.firstName;
            this.lastName = builder.lastName;
            this.leader = builder.leader;
            this.mobile = builder.mobile;
            this.postalCode = builder.postalCode;
            this.province = builder.province;
            this.purpose = builder.purpose;
            this.registrantOrganization = builder.registrantOrganization;
            this.registrantType = builder.registrantType;
            this.telArea = builder.telArea;
            this.telExt = builder.telExt;
            this.telZone = builder.telZone;
            this.telephone = builder.telephone;
            this.url = builder.url;
            this.zhAddress = builder.zhAddress;
            this.zhCity = builder.zhCity;
            this.zhProvince = builder.zhProvince;
            this.zhRegistrantName = builder.zhRegistrantName;
            this.zhRegistrantOrganization = builder.zhRegistrantOrganization;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Contactor create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return city
         */
        public String getCity() {
            return this.city;
        }

        /**
         * @return companyPinyin
         */
        public String getCompanyPinyin() {
            return this.companyPinyin;
        }

        /**
         * @return companySuoxie
         */
        public String getCompanySuoxie() {
            return this.companySuoxie;
        }

        /**
         * @return companyType
         */
        public String getCompanyType() {
            return this.companyType;
        }

        /**
         * @return country
         */
        public String getCountry() {
            return this.country;
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return faxArea
         */
        public String getFaxArea() {
            return this.faxArea;
        }

        /**
         * @return faxExt
         */
        public String getFaxExt() {
            return this.faxExt;
        }

        /**
         * @return faxNumber
         */
        public String getFaxNumber() {
            return this.faxNumber;
        }

        /**
         * @return faxZone
         */
        public String getFaxZone() {
            return this.faxZone;
        }

        /**
         * @return firstName
         */
        public String getFirstName() {
            return this.firstName;
        }

        /**
         * @return lastName
         */
        public String getLastName() {
            return this.lastName;
        }

        /**
         * @return leader
         */
        public String getLeader() {
            return this.leader;
        }

        /**
         * @return mobile
         */
        public String getMobile() {
            return this.mobile;
        }

        /**
         * @return postalCode
         */
        public String getPostalCode() {
            return this.postalCode;
        }

        /**
         * @return province
         */
        public String getProvince() {
            return this.province;
        }

        /**
         * @return purpose
         */
        public String getPurpose() {
            return this.purpose;
        }

        /**
         * @return registrantOrganization
         */
        public String getRegistrantOrganization() {
            return this.registrantOrganization;
        }

        /**
         * @return registrantType
         */
        public String getRegistrantType() {
            return this.registrantType;
        }

        /**
         * @return telArea
         */
        public String getTelArea() {
            return this.telArea;
        }

        /**
         * @return telExt
         */
        public String getTelExt() {
            return this.telExt;
        }

        /**
         * @return telZone
         */
        public String getTelZone() {
            return this.telZone;
        }

        /**
         * @return telephone
         */
        public String getTelephone() {
            return this.telephone;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        /**
         * @return zhAddress
         */
        public String getZhAddress() {
            return this.zhAddress;
        }

        /**
         * @return zhCity
         */
        public String getZhCity() {
            return this.zhCity;
        }

        /**
         * @return zhProvince
         */
        public String getZhProvince() {
            return this.zhProvince;
        }

        /**
         * @return zhRegistrantName
         */
        public String getZhRegistrantName() {
            return this.zhRegistrantName;
        }

        /**
         * @return zhRegistrantOrganization
         */
        public String getZhRegistrantOrganization() {
            return this.zhRegistrantOrganization;
        }

        public static final class Builder {
            private String address; 
            private String city; 
            private String companyPinyin; 
            private String companySuoxie; 
            private String companyType; 
            private String country; 
            private String email; 
            private String faxArea; 
            private String faxExt; 
            private String faxNumber; 
            private String faxZone; 
            private String firstName; 
            private String lastName; 
            private String leader; 
            private String mobile; 
            private String postalCode; 
            private String province; 
            private String purpose; 
            private String registrantOrganization; 
            private String registrantType; 
            private String telArea; 
            private String telExt; 
            private String telZone; 
            private String telephone; 
            private String url; 
            private String zhAddress; 
            private String zhCity; 
            private String zhProvince; 
            private String zhRegistrantName; 
            private String zhRegistrantOrganization; 

            private Builder() {
            } 

            private Builder(Contactor model) {
                this.address = model.address;
                this.city = model.city;
                this.companyPinyin = model.companyPinyin;
                this.companySuoxie = model.companySuoxie;
                this.companyType = model.companyType;
                this.country = model.country;
                this.email = model.email;
                this.faxArea = model.faxArea;
                this.faxExt = model.faxExt;
                this.faxNumber = model.faxNumber;
                this.faxZone = model.faxZone;
                this.firstName = model.firstName;
                this.lastName = model.lastName;
                this.leader = model.leader;
                this.mobile = model.mobile;
                this.postalCode = model.postalCode;
                this.province = model.province;
                this.purpose = model.purpose;
                this.registrantOrganization = model.registrantOrganization;
                this.registrantType = model.registrantType;
                this.telArea = model.telArea;
                this.telExt = model.telExt;
                this.telZone = model.telZone;
                this.telephone = model.telephone;
                this.url = model.url;
                this.zhAddress = model.zhAddress;
                this.zhCity = model.zhCity;
                this.zhProvince = model.zhProvince;
                this.zhRegistrantName = model.zhRegistrantName;
                this.zhRegistrantOrganization = model.zhRegistrantOrganization;
            } 

            /**
             * <p>The address in English.</p>
             * 
             * <strong>example:</strong>
             * <p>1 Example Road</p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>The city in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou</p>
             */
            public Builder city(String city) {
                this.city = city;
                return this;
            }

            /**
             * <p>The pinyin of the registrant name.</p>
             * 
             * <strong>example:</strong>
             * <p>Shi Li Ke Ji You Xian Gong Si</p>
             */
            public Builder companyPinyin(String companyPinyin) {
                this.companyPinyin = companyPinyin;
                return this;
            }

            /**
             * <p>The abbreviation of the registrant name.</p>
             * 
             * <strong>example:</strong>
             * <p>SLKJ</p>
             */
            public Builder companySuoxie(String companySuoxie) {
                this.companySuoxie = companySuoxie;
                return this;
            }

            /**
             * <p>The organization type.</p>
             * 
             * <strong>example:</strong>
             * <p>S18</p>
             */
            public Builder companyType(String companyType) {
                this.companyType = companyType;
                return this;
            }

            /**
             * <p>The country or region code.</p>
             * 
             * <strong>example:</strong>
             * <p>CN</p>
             */
            public Builder country(String country) {
                this.country = country;
                return this;
            }

            /**
             * <p>The email address of the new registrant.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:holder@example.com">holder@example.com</a></p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The international area code of the fax number.</p>
             * 
             * <strong>example:</strong>
             * <p>86</p>
             */
            public Builder faxArea(String faxArea) {
                this.faxArea = faxArea;
                return this;
            }

            /**
             * <p>The fax extension number.</p>
             * 
             * <strong>example:</strong>
             * <p>1234</p>
             */
            public Builder faxExt(String faxExt) {
                this.faxExt = faxExt;
                return this;
            }

            /**
             * <p>The fax number.</p>
             * 
             * <strong>example:</strong>
             * <p>00000000</p>
             */
            public Builder faxNumber(String faxNumber) {
                this.faxNumber = faxNumber;
                return this;
            }

            /**
             * <p>The regional area code of the fax number.</p>
             * 
             * <strong>example:</strong>
             * <p>571</p>
             */
            public Builder faxZone(String faxZone) {
                this.faxZone = faxZone;
                return this;
            }

            /**
             * <p>The first name of the contact in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Example</p>
             */
            public Builder firstName(String firstName) {
                this.firstName = firstName;
                return this;
            }

            /**
             * <p>The last name of the contact in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Li</p>
             */
            public Builder lastName(String lastName) {
                this.lastName = lastName;
                return this;
            }

            /**
             * <p>The person in charge.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample person in charge</p>
             */
            public Builder leader(String leader) {
                this.leader = leader;
                return this;
            }

            /**
             * <p>The mobile phone number.</p>
             * 
             * <strong>example:</strong>
             * <p>1380000****</p>
             */
            public Builder mobile(String mobile) {
                this.mobile = mobile;
                return this;
            }

            /**
             * <p>The postal code.</p>
             * 
             * <strong>example:</strong>
             * <p>310000</p>
             */
            public Builder postalCode(String postalCode) {
                this.postalCode = postalCode;
                return this;
            }

            /**
             * <p>The province in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhejiang</p>
             */
            public Builder province(String province) {
                this.province = province;
                return this;
            }

            /**
             * <p>The purpose of the domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>Corporate website</p>
             */
            public Builder purpose(String purpose) {
                this.purpose = purpose;
                return this;
            }

            /**
             * <p>The name of the registrant in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Example Technology Co., Ltd.</p>
             */
            public Builder registrantOrganization(String registrantOrganization) {
                this.registrantOrganization = registrantOrganization;
                return this;
            }

            /**
             * <p>The registrant type. Valid values: 1: Individual. 2: Enterprise.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder registrantType(String registrantType) {
                this.registrantType = registrantType;
                return this;
            }

            /**
             * <p>The international area code of the telephone number.</p>
             * 
             * <strong>example:</strong>
             * <p>86</p>
             */
            public Builder telArea(String telArea) {
                this.telArea = telArea;
                return this;
            }

            /**
             * <p>The telephone extension number.</p>
             * 
             * <strong>example:</strong>
             * <p>1234</p>
             */
            public Builder telExt(String telExt) {
                this.telExt = telExt;
                return this;
            }

            /**
             * <p>The regional area code of the telephone number.</p>
             * 
             * <strong>example:</strong>
             * <p>571</p>
             */
            public Builder telZone(String telZone) {
                this.telZone = telZone;
                return this;
            }

            /**
             * <p>The telephone number.</p>
             * 
             * <strong>example:</strong>
             * <p>00000000</p>
             */
            public Builder telephone(String telephone) {
                this.telephone = telephone;
                return this;
            }

            /**
             * <p>The website address.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.example.com">https://www.example.com</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * <p>The address in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>示例路 1 号</p>
             */
            public Builder zhAddress(String zhAddress) {
                this.zhAddress = zhAddress;
                return this;
            }

            /**
             * <p>The city in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>杭州</p>
             */
            public Builder zhCity(String zhCity) {
                this.zhCity = zhCity;
                return this;
            }

            /**
             * <p>The province in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>浙江</p>
             */
            public Builder zhProvince(String zhProvince) {
                this.zhProvince = zhProvince;
                return this;
            }

            /**
             * <p>The name of the contact in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>示例联系人</p>
             */
            public Builder zhRegistrantName(String zhRegistrantName) {
                this.zhRegistrantName = zhRegistrantName;
                return this;
            }

            /**
             * <p>The name of the registrant in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>示例科技有限公司</p>
             */
            public Builder zhRegistrantOrganization(String zhRegistrantOrganization) {
                this.zhRegistrantOrganization = zhRegistrantOrganization;
                return this;
            }

            public Contactor build() {
                return new Contactor(this);
            } 

        } 

    }
    /**
     * 
     * {@link RealNameContactData} extends {@link TeaModel}
     *
     * <p>RealNameContactData</p>
     */
    public static class ProductContacts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Extensions")
        private java.util.Map<String, ?> extensions;

        @com.aliyun.core.annotation.NameInMap("ProductId")
        private String productId;

        @com.aliyun.core.annotation.NameInMap("Suffix")
        @com.aliyun.core.annotation.Validation(required = true)
        private String suffix;

        private ProductContacts(Builder builder) {
            this.extensions = builder.extensions;
            this.productId = builder.productId;
            this.suffix = builder.suffix;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProductContacts create() {
            return builder().build();
        }

        /**
         * @return extensions
         */
        public java.util.Map<String, ?> getExtensions() {
            return this.extensions;
        }

        /**
         * @return productId
         */
        public String getProductId() {
            return this.productId;
        }

        /**
         * @return suffix
         */
        public String getSuffix() {
            return this.suffix;
        }

        public static final class Builder {
            private java.util.Map<String, ?> extensions; 
            private String productId; 
            private String suffix; 

            private Builder() {
            } 

            private Builder(ProductContacts model) {
                this.extensions = model.extensions;
                this.productId = model.productId;
                this.suffix = model.suffix;
            } 

            /**
             * <p>The extension fields for the suffix and applicable product, passed as a JSON object while retaining the value types and nested structure.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;nexusCategory&quot;:&quot;C21&quot;,&quot;appPurpose&quot;:&quot;P2&quot;}</p>
             */
            public Builder extensions(java.util.Map<String, ?> extensions) {
                this.extensions = extensions;
                return this;
            }

            /**
             * <p>The optional target product ID. An empty value indicates general information for the suffix, and a non-empty value indicates product-specific information.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder productId(String productId) {
                this.productId = productId;
                return this;
            }

            /**
             * <p>The full domain name suffix without a leading dot, such as com and com.cn.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>us</p>
             */
            public Builder suffix(String suffix) {
                this.suffix = suffix;
                return this;
            }

            public ProductContacts build() {
                return new ProductContacts(this);
            } 

        } 

    }
    /**
     * 
     * {@link RealNameContactData} extends {@link TeaModel}
     *
     * <p>RealNameContactData</p>
     */
    public static class RealNameCredentials extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CredentialsFileContent")
        @com.aliyun.core.annotation.Validation(required = true)
        private String credentialsFileContent;

        @com.aliyun.core.annotation.NameInMap("CredentialsFileName")
        private String credentialsFileName;

        @com.aliyun.core.annotation.NameInMap("CredentialsNo")
        private String credentialsNo;

        @com.aliyun.core.annotation.NameInMap("CredentialsType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String credentialsType;

        @com.aliyun.core.annotation.NameInMap("RealNameRole")
        private String realNameRole;

        private RealNameCredentials(Builder builder) {
            this.credentialsFileContent = builder.credentialsFileContent;
            this.credentialsFileName = builder.credentialsFileName;
            this.credentialsNo = builder.credentialsNo;
            this.credentialsType = builder.credentialsType;
            this.realNameRole = builder.realNameRole;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RealNameCredentials create() {
            return builder().build();
        }

        /**
         * @return credentialsFileContent
         */
        public String getCredentialsFileContent() {
            return this.credentialsFileContent;
        }

        /**
         * @return credentialsFileName
         */
        public String getCredentialsFileName() {
            return this.credentialsFileName;
        }

        /**
         * @return credentialsNo
         */
        public String getCredentialsNo() {
            return this.credentialsNo;
        }

        /**
         * @return credentialsType
         */
        public String getCredentialsType() {
            return this.credentialsType;
        }

        /**
         * @return realNameRole
         */
        public String getRealNameRole() {
            return this.realNameRole;
        }

        public static final class Builder {
            private String credentialsFileContent; 
            private String credentialsFileName; 
            private String credentialsNo; 
            private String credentialsType; 
            private String realNameRole; 

            private Builder() {
            } 

            private Builder(RealNameCredentials model) {
                this.credentialsFileContent = model.credentialsFileContent;
                this.credentialsFileName = model.credentialsFileName;
                this.credentialsNo = model.credentialsNo;
                this.credentialsType = model.credentialsType;
                this.realNameRole = model.realNameRole;
            } 

            /**
             * <p>The standard Base64 content of the original file bytes, encoded in a single line.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+aR2kAAAAASUVORK5CYII=</p>
             */
            public Builder credentialsFileContent(String credentialsFileContent) {
                this.credentialsFileContent = credentialsFileContent;
                return this;
            }

            /**
             * <p>The file name of the material, including the file name extension. This parameter is optional if the original material has no name.</p>
             * 
             * <strong>example:</strong>
             * <p>business-license.png</p>
             */
            public Builder credentialsFileName(String credentialsFileName) {
                this.credentialsFileName = credentialsFileName;
                return this;
            }

            /**
             * <p>The certificate number. This parameter is optional for SQB and QT, but required for other types.</p>
             * 
             * <strong>example:</strong>
             * <p>91330000**********</p>
             */
            public Builder credentialsNo(String credentialsNo) {
                this.credentialsNo = credentialsNo;
                return this;
            }

            /**
             * <p>The code of the original certificate type, validated against the types supported by the common module.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>YYZZ</p>
             */
            public Builder credentialsType(String credentialsType) {
                this.credentialsType = credentialsType;
                return this;
            }

            /**
             * <p>The existing certificate purpose for the current material. For registration, you can pass SUBJECT, CONTACT, or SUPPLEMENT. This parameter is optional if missing.</p>
             * 
             * <strong>example:</strong>
             * <p>SUBJECT</p>
             */
            public Builder realNameRole(String realNameRole) {
                this.realNameRole = realNameRole;
                return this;
            }

            public RealNameCredentials build() {
                return new RealNameCredentials(this);
            } 

        } 

    }
    /**
     * 
     * {@link RealNameContactData} extends {@link TeaModel}
     *
     * <p>RealNameContactData</p>
     */
    public static class Results extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuditInterface")
        private String auditInterface;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("IanaId")
        private Integer ianaId;

        @com.aliyun.core.annotation.NameInMap("RegistrantId")
        private String registrantId;

        @com.aliyun.core.annotation.NameInMap("RegistrarAuditStatus")
        private String registrarAuditStatus;

        @com.aliyun.core.annotation.NameInMap("Registry")
        private String registry;

        @com.aliyun.core.annotation.NameInMap("ResultId")
        private String resultId;

        @com.aliyun.core.annotation.NameInMap("Rnvc")
        private String rnvc;

        @com.aliyun.core.annotation.NameInMap("Stage")
        private String stage;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        @com.aliyun.core.annotation.NameInMap("VspContactId")
        private String vspContactId;

        private Results(Builder builder) {
            this.auditInterface = builder.auditInterface;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.ianaId = builder.ianaId;
            this.registrantId = builder.registrantId;
            this.registrarAuditStatus = builder.registrarAuditStatus;
            this.registry = builder.registry;
            this.resultId = builder.resultId;
            this.rnvc = builder.rnvc;
            this.stage = builder.stage;
            this.status = builder.status;
            this.vspContactId = builder.vspContactId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Results create() {
            return builder().build();
        }

        /**
         * @return auditInterface
         */
        public String getAuditInterface() {
            return this.auditInterface;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return ianaId
         */
        public Integer getIanaId() {
            return this.ianaId;
        }

        /**
         * @return registrantId
         */
        public String getRegistrantId() {
            return this.registrantId;
        }

        /**
         * @return registrarAuditStatus
         */
        public String getRegistrarAuditStatus() {
            return this.registrarAuditStatus;
        }

        /**
         * @return registry
         */
        public String getRegistry() {
            return this.registry;
        }

        /**
         * @return resultId
         */
        public String getResultId() {
            return this.resultId;
        }

        /**
         * @return rnvc
         */
        public String getRnvc() {
            return this.rnvc;
        }

        /**
         * @return stage
         */
        public String getStage() {
            return this.stage;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return vspContactId
         */
        public String getVspContactId() {
            return this.vspContactId;
        }

        public static final class Builder {
            private String auditInterface; 
            private String errorCode; 
            private String errorMessage; 
            private Integer ianaId; 
            private String registrantId; 
            private String registrarAuditStatus; 
            private String registry; 
            private String resultId; 
            private String rnvc; 
            private String stage; 
            private String status; 
            private String vspContactId; 

            private Builder() {
            } 

            private Builder(Results model) {
                this.auditInterface = model.auditInterface;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.ianaId = model.ianaId;
                this.registrantId = model.registrantId;
                this.registrarAuditStatus = model.registrarAuditStatus;
                this.registry = model.registry;
                this.resultId = model.resultId;
                this.rnvc = model.rnvc;
                this.stage = model.stage;
                this.status = model.status;
                this.vspContactId = model.vspContactId;
            } 

            /**
             * <p>The actual audit channel. Available successful results must include the channel.</p>
             * 
             * <strong>example:</strong>
             * <p>cn</p>
             */
            public Builder auditInterface(String auditInterface) {
                this.auditInterface = auditInterface;
                return this;
            }

            /**
             * <p>The failure category of the original audit result.</p>
             * 
             * <strong>example:</strong>
             * <p>RealNameVerificationFailed</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The security failure description of the original audit result.</p>
             * 
             * <strong>example:</strong>
             * <p>Real-name verification failed</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The IANA ID of the registrar, keeping the actual value.</p>
             * 
             * <strong>example:</strong>
             * <p>1599</p>
             */
            public Builder ianaId(Integer ianaId) {
                this.ianaId = ianaId;
                return this;
            }

            /**
             * <p>The registry contact ID of the successful result.</p>
             * 
             * <strong>example:</strong>
             * <p>EXAMPLE-REGISTRANT</p>
             */
            public Builder registrantId(String registrantId) {
                this.registrantId = registrantId;
                return this;
            }

            /**
             * <p>The initial audit status, which uses the Basic result.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder registrarAuditStatus(String registrarAuditStatus) {
                this.registrarAuditStatus = registrarAuditStatus;
                return this;
            }

            /**
             * <p>The registry to which the real-name verification result applies, such as cnnic and cnnic_intl.</p>
             * 
             * <strong>example:</strong>
             * <p>cnnic</p>
             */
            public Builder registry(String registry) {
                this.registry = registry;
                return this;
            }

            /**
             * <p>The identifier of the actual audit result. This parameter is optional if the result is not generated or is missing historically.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789</p>
             */
            public Builder resultId(String resultId) {
                this.resultId = resultId;
                return this;
            }

            /**
             * <p>The real-name verification code of the successful result.</p>
             * 
             * <strong>example:</strong>
             * <p>EXAMPLE-RNVC</p>
             */
            public Builder rnvc(String rnvc) {
                this.rnvc = rnvc;
                return this;
            }

            /**
             * <p>The actual audit stage of the audit target.</p>
             * 
             * <strong>example:</strong>
             * <p>COMPLETED</p>
             */
            public Builder stage(String stage) {
                this.stage = stage;
                return this;
            }

            /**
             * <p>The result status of the audit target, which uses the status values of Basic.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The vendor contact ID of the successful result.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678</p>
             */
            public Builder vspContactId(String vspContactId) {
                this.vspContactId = vspContactId;
                return this;
            }

            public Results build() {
                return new Results(this);
            } 

        } 

    }
    /**
     * 
     * {@link RealNameContactData} extends {@link TeaModel}
     *
     * <p>RealNameContactData</p>
     */
    public static class RealNameEvidence extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Results")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Results> results;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        private RealNameEvidence(Builder builder) {
            this.results = builder.results;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RealNameEvidence create() {
            return builder().build();
        }

        /**
         * @return results
         */
        public java.util.List<Results> getResults() {
            return this.results;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private java.util.List<Results> results; 
            private String status; 

            private Builder() {
            } 

            private Builder(RealNameEvidence model) {
                this.results = model.results;
                this.status = model.status;
            } 

            /**
             * <p>The real-name verification results for each audit target, passed as a JSON array.</p>
             * <p>This parameter is required.</p>
             */
            public Builder results(java.util.List<Results> results) {
                this.results = results;
                return this;
            }

            /**
             * <p>The status of the entire set of real-name verification results, which uses the status values of Basic.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public RealNameEvidence build() {
                return new RealNameEvidence(this);
            } 

        } 

    }
}
