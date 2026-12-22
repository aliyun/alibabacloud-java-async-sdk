// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link ListAuthorizedDataServiceApiDetailsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAuthorizedDataServiceApiDetailsResponseBody</p>
 */
public class ListAuthorizedDataServiceApiDetailsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private Result result;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListAuthorizedDataServiceApiDetailsResponseBody(Builder builder) {
        this.code = builder.code;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.result = builder.result;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAuthorizedDataServiceApiDetailsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public Result getResult() {
        return this.result;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Result result; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListAuthorizedDataServiceApiDetailsResponseBody model) {
            this.code = model.code;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.result = model.result;
            this.success = model.success;
        } 

        /**
         * <p>The error code. OK indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid parameter</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The query result.</p>
         */
        public Builder result(Result result) {
            this.result = result;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListAuthorizedDataServiceApiDetailsResponseBody build() {
            return new ListAuthorizedDataServiceApiDetailsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAuthorizedDataServiceApiDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAuthorizedDataServiceApiDetailsResponseBody</p>
     */
    public static class AuthorizedDevReturnParameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExampleValue")
        private String exampleValue;

        @com.aliyun.core.annotation.NameInMap("IsAuthorized")
        private Integer isAuthorized;

        @com.aliyun.core.annotation.NameInMap("ParameterDataType")
        private Integer parameterDataType;

        @com.aliyun.core.annotation.NameInMap("ParameterDescription")
        private String parameterDescription;

        @com.aliyun.core.annotation.NameInMap("ParameterName")
        private String parameterName;

        private AuthorizedDevReturnParameters(Builder builder) {
            this.exampleValue = builder.exampleValue;
            this.isAuthorized = builder.isAuthorized;
            this.parameterDataType = builder.parameterDataType;
            this.parameterDescription = builder.parameterDescription;
            this.parameterName = builder.parameterName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuthorizedDevReturnParameters create() {
            return builder().build();
        }

        /**
         * @return exampleValue
         */
        public String getExampleValue() {
            return this.exampleValue;
        }

        /**
         * @return isAuthorized
         */
        public Integer getIsAuthorized() {
            return this.isAuthorized;
        }

        /**
         * @return parameterDataType
         */
        public Integer getParameterDataType() {
            return this.parameterDataType;
        }

        /**
         * @return parameterDescription
         */
        public String getParameterDescription() {
            return this.parameterDescription;
        }

        /**
         * @return parameterName
         */
        public String getParameterName() {
            return this.parameterName;
        }

        public static final class Builder {
            private String exampleValue; 
            private Integer isAuthorized; 
            private Integer parameterDataType; 
            private String parameterDescription; 
            private String parameterName; 

            private Builder() {
            } 

            private Builder(AuthorizedDevReturnParameters model) {
                this.exampleValue = model.exampleValue;
                this.isAuthorized = model.isAuthorized;
                this.parameterDataType = model.parameterDataType;
                this.parameterDescription = model.parameterDescription;
                this.parameterName = model.parameterName;
            } 

            /**
             * <p>The example value.</p>
             * 
             * <strong>example:</strong>
             * <p>example1</p>
             */
            public Builder exampleValue(String exampleValue) {
                this.exampleValue = exampleValue;
                return this;
            }

            /**
             * <p>The authorization status of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder isAuthorized(Integer isAuthorized) {
                this.isAuthorized = isAuthorized;
                return this;
            }

            /**
             * <p>The data type of the parameter. Valid values:</p>
             * <ul>
             * <li>3: Long integer.</li>
             * <li>0: String.</li>
             * <li>4: Single-precision floating-point number.</li>
             * <li>11: Array.</li>
             * <li>8: Binary data.</li>
             * <li>2: Short integer.</li>
             * <li>10: Date and time in the yyyy-MM-dd HH:mm:ss format.</li>
             * <li>1: Integer.</li>
             * <li>12: Integer array.</li>
             * <li>9: High-precision decimal number.</li>
             * <li>6: Byte.</li>
             * <li>5: Double-precision floating-point number.</li>
             * <li>13: String array.</li>
             * <li>7: Boolean.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder parameterDataType(Integer parameterDataType) {
                this.parameterDataType = parameterDataType;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>description1</p>
             */
            public Builder parameterDescription(String parameterDescription) {
                this.parameterDescription = parameterDescription;
                return this;
            }

            /**
             * <p>The name of the parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>param1</p>
             */
            public Builder parameterName(String parameterName) {
                this.parameterName = parameterName;
                return this;
            }

            public AuthorizedDevReturnParameters build() {
                return new AuthorizedDevReturnParameters(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAuthorizedDataServiceApiDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAuthorizedDataServiceApiDetailsResponseBody</p>
     */
    public static class AuthorizedProdReturnParameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExampleValue")
        private String exampleValue;

        @com.aliyun.core.annotation.NameInMap("IsAuthorized")
        private Integer isAuthorized;

        @com.aliyun.core.annotation.NameInMap("ParameterDataType")
        private Integer parameterDataType;

        @com.aliyun.core.annotation.NameInMap("ParameterDescription")
        private String parameterDescription;

        @com.aliyun.core.annotation.NameInMap("ParameterName")
        private String parameterName;

        private AuthorizedProdReturnParameters(Builder builder) {
            this.exampleValue = builder.exampleValue;
            this.isAuthorized = builder.isAuthorized;
            this.parameterDataType = builder.parameterDataType;
            this.parameterDescription = builder.parameterDescription;
            this.parameterName = builder.parameterName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuthorizedProdReturnParameters create() {
            return builder().build();
        }

        /**
         * @return exampleValue
         */
        public String getExampleValue() {
            return this.exampleValue;
        }

        /**
         * @return isAuthorized
         */
        public Integer getIsAuthorized() {
            return this.isAuthorized;
        }

        /**
         * @return parameterDataType
         */
        public Integer getParameterDataType() {
            return this.parameterDataType;
        }

        /**
         * @return parameterDescription
         */
        public String getParameterDescription() {
            return this.parameterDescription;
        }

        /**
         * @return parameterName
         */
        public String getParameterName() {
            return this.parameterName;
        }

        public static final class Builder {
            private String exampleValue; 
            private Integer isAuthorized; 
            private Integer parameterDataType; 
            private String parameterDescription; 
            private String parameterName; 

            private Builder() {
            } 

            private Builder(AuthorizedProdReturnParameters model) {
                this.exampleValue = model.exampleValue;
                this.isAuthorized = model.isAuthorized;
                this.parameterDataType = model.parameterDataType;
                this.parameterDescription = model.parameterDescription;
                this.parameterName = model.parameterName;
            } 

            /**
             * <p>The example value.</p>
             * 
             * <strong>example:</strong>
             * <p>example1</p>
             */
            public Builder exampleValue(String exampleValue) {
                this.exampleValue = exampleValue;
                return this;
            }

            /**
             * <p>The authorization status of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder isAuthorized(Integer isAuthorized) {
                this.isAuthorized = isAuthorized;
                return this;
            }

            /**
             * <p>The data type of the parameter. Valid values:</p>
             * <ul>
             * <li>3: Long integer.</li>
             * <li>0: String.</li>
             * <li>4: Single-precision floating-point number.</li>
             * <li>11: Array.</li>
             * <li>8: Binary data.</li>
             * <li>2: Short integer.</li>
             * <li>10: Date and time in the yyyy-MM-dd HH:mm:ss format.</li>
             * <li>1: Integer.</li>
             * <li>12: Integer array.</li>
             * <li>9: High-precision decimal number.</li>
             * <li>6: Byte.</li>
             * <li>5: Double-precision floating-point number.</li>
             * <li>13: String array.</li>
             * <li>7: Boolean.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder parameterDataType(Integer parameterDataType) {
                this.parameterDataType = parameterDataType;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>description1</p>
             */
            public Builder parameterDescription(String parameterDescription) {
                this.parameterDescription = parameterDescription;
                return this;
            }

            /**
             * <p>The name of the parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>param1</p>
             */
            public Builder parameterName(String parameterName) {
                this.parameterName = parameterName;
                return this;
            }

            public AuthorizedProdReturnParameters build() {
                return new AuthorizedProdReturnParameters(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAuthorizedDataServiceApiDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAuthorizedDataServiceApiDetailsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiId")
        private Long apiId;

        @com.aliyun.core.annotation.NameInMap("ApiName")
        private String apiName;

        @com.aliyun.core.annotation.NameInMap("AppId")
        private Long appId;

        @com.aliyun.core.annotation.NameInMap("AuthType")
        private String authType;

        @com.aliyun.core.annotation.NameInMap("AuthorizedDevReturnParameters")
        private java.util.List<AuthorizedDevReturnParameters> authorizedDevReturnParameters;

        @com.aliyun.core.annotation.NameInMap("AuthorizedProdReturnParameters")
        private java.util.List<AuthorizedProdReturnParameters> authorizedProdReturnParameters;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DevAuthPeriod")
        private String devAuthPeriod;

        @com.aliyun.core.annotation.NameInMap("ProdAuthPeriod")
        private String prodAuthPeriod;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        private Data(Builder builder) {
            this.apiId = builder.apiId;
            this.apiName = builder.apiName;
            this.appId = builder.appId;
            this.authType = builder.authType;
            this.authorizedDevReturnParameters = builder.authorizedDevReturnParameters;
            this.authorizedProdReturnParameters = builder.authorizedProdReturnParameters;
            this.description = builder.description;
            this.devAuthPeriod = builder.devAuthPeriod;
            this.prodAuthPeriod = builder.prodAuthPeriod;
            this.projectId = builder.projectId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return apiId
         */
        public Long getApiId() {
            return this.apiId;
        }

        /**
         * @return apiName
         */
        public String getApiName() {
            return this.apiName;
        }

        /**
         * @return appId
         */
        public Long getAppId() {
            return this.appId;
        }

        /**
         * @return authType
         */
        public String getAuthType() {
            return this.authType;
        }

        /**
         * @return authorizedDevReturnParameters
         */
        public java.util.List<AuthorizedDevReturnParameters> getAuthorizedDevReturnParameters() {
            return this.authorizedDevReturnParameters;
        }

        /**
         * @return authorizedProdReturnParameters
         */
        public java.util.List<AuthorizedProdReturnParameters> getAuthorizedProdReturnParameters() {
            return this.authorizedProdReturnParameters;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return devAuthPeriod
         */
        public String getDevAuthPeriod() {
            return this.devAuthPeriod;
        }

        /**
         * @return prodAuthPeriod
         */
        public String getProdAuthPeriod() {
            return this.prodAuthPeriod;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        public static final class Builder {
            private Long apiId; 
            private String apiName; 
            private Long appId; 
            private String authType; 
            private java.util.List<AuthorizedDevReturnParameters> authorizedDevReturnParameters; 
            private java.util.List<AuthorizedProdReturnParameters> authorizedProdReturnParameters; 
            private String description; 
            private String devAuthPeriod; 
            private String prodAuthPeriod; 
            private Long projectId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.apiId = model.apiId;
                this.apiName = model.apiName;
                this.appId = model.appId;
                this.authType = model.authType;
                this.authorizedDevReturnParameters = model.authorizedDevReturnParameters;
                this.authorizedProdReturnParameters = model.authorizedProdReturnParameters;
                this.description = model.description;
                this.devAuthPeriod = model.devAuthPeriod;
                this.prodAuthPeriod = model.prodAuthPeriod;
                this.projectId = model.projectId;
            } 

            /**
             * <p>API_ID</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder apiId(Long apiId) {
                this.apiId = apiId;
                return this;
            }

            /**
             * <p>The name of the API.</p>
             * 
             * <strong>example:</strong>
             * <p>GetData</p>
             */
            public Builder apiName(String apiName) {
                this.apiName = apiName;
                return this;
            }

            /**
             * <p>The ID of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder appId(Long appId) {
                this.appId = appId;
                return this;
            }

            /**
             * <p>The permission type.</p>
             * 
             * <strong>example:</strong>
             * <p>Usage permission</p>
             */
            public Builder authType(String authType) {
                this.authType = authType;
                return this;
            }

            /**
             * <p>The list of authorized fields for the API in the development environment.</p>
             */
            public Builder authorizedDevReturnParameters(java.util.List<AuthorizedDevReturnParameters> authorizedDevReturnParameters) {
                this.authorizedDevReturnParameters = authorizedDevReturnParameters;
                return this;
            }

            /**
             * <p>The list of authorized fields for the API in the production environment.</p>
             */
            public Builder authorizedProdReturnParameters(java.util.List<AuthorizedProdReturnParameters> authorizedProdReturnParameters) {
                this.authorizedProdReturnParameters = authorizedProdReturnParameters;
                return this;
            }

            /**
             * <p>The description of the API.</p>
             * 
             * <strong>example:</strong>
             * <p>Description1</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The validity period of API permissions in the development environment.</p>
             * 
             * <strong>example:</strong>
             * <p>2035-12-31</p>
             */
            public Builder devAuthPeriod(String devAuthPeriod) {
                this.devAuthPeriod = devAuthPeriod;
                return this;
            }

            /**
             * <p>The validity period of API permissions in the production environment.</p>
             * 
             * <strong>example:</strong>
             * <p>2035-12-31</p>
             */
            public Builder prodAuthPeriod(String prodAuthPeriod) {
                this.prodAuthPeriod = prodAuthPeriod;
                return this;
            }

            /**
             * <p>The ID of the data service project.</p>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAuthorizedDataServiceApiDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAuthorizedDataServiceApiDetailsResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<Data> data;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private Result(Builder builder) {
            this.data = builder.data;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public java.util.List<Data> getData() {
            return this.data;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Data> data; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.data = model.data;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of authorized API details.</p>
             */
            public Builder data(java.util.List<Data> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The total count.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
}
