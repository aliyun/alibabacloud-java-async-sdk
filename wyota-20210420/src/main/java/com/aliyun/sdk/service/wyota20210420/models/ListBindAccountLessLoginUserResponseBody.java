// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link ListBindAccountLessLoginUserResponseBody} extends {@link TeaModel}
 *
 * <p>ListBindAccountLessLoginUserResponseBody</p>
 */
public class ListBindAccountLessLoginUserResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListBindAccountLessLoginUserResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListBindAccountLessLoginUserResponseBody create() {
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
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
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
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private java.util.List<Data> data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListBindAccountLessLoginUserResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code that indicates the business processing result. You can use this code along with the error message for troubleshooting when a call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>PARAM_ERROR</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of users with password-free logon.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>parameter error</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful. Valid values: true: Successful. false: Failed.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListBindAccountLessLoginUserResponseBody build() {
            return new ListBindAccountLessLoginUserResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListBindAccountLessLoginUserResponseBody} extends {@link TeaModel}
     *
     * <p>ListBindAccountLessLoginUserResponseBody</p>
     */
    public static class Clients extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClientType")
        private Integer clientType;

        @com.aliyun.core.annotation.NameInMap("SerialNumber")
        private String serialNumber;

        @com.aliyun.core.annotation.NameInMap("Uuid")
        private String uuid;

        private Clients(Builder builder) {
            this.clientType = builder.clientType;
            this.serialNumber = builder.serialNumber;
            this.uuid = builder.uuid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Clients create() {
            return builder().build();
        }

        /**
         * @return clientType
         */
        public Integer getClientType() {
            return this.clientType;
        }

        /**
         * @return serialNumber
         */
        public String getSerialNumber() {
            return this.serialNumber;
        }

        /**
         * @return uuid
         */
        public String getUuid() {
            return this.uuid;
        }

        public static final class Builder {
            private Integer clientType; 
            private String serialNumber; 
            private String uuid; 

            private Builder() {
            } 

            private Builder(Clients model) {
                this.clientType = model.clientType;
                this.serialNumber = model.serialNumber;
                this.uuid = model.uuid;
            } 

            /**
             * <p>The terminal type. Valid values: 1: Zero client. 2: Soft client.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder clientType(Integer clientType) {
                this.clientType = clientType;
                return this;
            }

            /**
             * <p>The serial number.</p>
             * 
             * <strong>example:</strong>
             * <p>ODN49YQCPQYC****</p>
             */
            public Builder serialNumber(String serialNumber) {
                this.serialNumber = serialNumber;
                return this;
            }

            /**
             * <p>uuid</p>
             * 
             * <strong>example:</strong>
             * <p>04873D3898B51A7DF2455C1E1DC9****</p>
             */
            public Builder uuid(String uuid) {
                this.uuid = uuid;
                return this;
            }

            public Clients build() {
                return new Clients(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListBindAccountLessLoginUserResponseBody} extends {@link TeaModel}
     *
     * <p>ListBindAccountLessLoginUserResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BindCount")
        private Integer bindCount;

        @com.aliyun.core.annotation.NameInMap("Clients")
        private java.util.List<Clients> clients;

        @com.aliyun.core.annotation.NameInMap("EndUserId")
        private String endUserId;

        @com.aliyun.core.annotation.NameInMap("IsBindDevice")
        private Boolean isBindDevice;

        @com.aliyun.core.annotation.NameInMap("UserType")
        private String userType;

        private Data(Builder builder) {
            this.bindCount = builder.bindCount;
            this.clients = builder.clients;
            this.endUserId = builder.endUserId;
            this.isBindDevice = builder.isBindDevice;
            this.userType = builder.userType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return bindCount
         */
        public Integer getBindCount() {
            return this.bindCount;
        }

        /**
         * @return clients
         */
        public java.util.List<Clients> getClients() {
            return this.clients;
        }

        /**
         * @return endUserId
         */
        public String getEndUserId() {
            return this.endUserId;
        }

        /**
         * @return isBindDevice
         */
        public Boolean getIsBindDevice() {
            return this.isBindDevice;
        }

        /**
         * @return userType
         */
        public String getUserType() {
            return this.userType;
        }

        public static final class Builder {
            private Integer bindCount; 
            private java.util.List<Clients> clients; 
            private String endUserId; 
            private Boolean isBindDevice; 
            private String userType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.bindCount = model.bindCount;
                this.clients = model.clients;
                this.endUserId = model.endUserId;
                this.isBindDevice = model.isBindDevice;
                this.userType = model.userType;
            } 

            /**
             * <p>The number of terminals with password-free logon.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder bindCount(Integer bindCount) {
                this.bindCount = bindCount;
                return this;
            }

            /**
             * <p>The list of terminals restricted for logon.</p>
             */
            public Builder clients(java.util.List<Clients> clients) {
                this.clients = clients;
                return this;
            }

            /**
             * <p>The convenience account.</p>
             * 
             * <strong>example:</strong>
             * <p>user-001</p>
             */
            public Builder endUserId(String endUserId) {
                this.endUserId = endUserId;
                return this;
            }

            /**
             * <p>Indicates whether the terminal is bound for password-free logon.</p>
             */
            public Builder isBindDevice(Boolean isBindDevice) {
                this.isBindDevice = isBindDevice;
                return this;
            }

            /**
             * <p>The user type. Valid values: SIMPLE, AD.</p>
             * 
             * <strong>example:</strong>
             * <p>SIMPLE</p>
             */
            public Builder userType(String userType) {
                this.userType = userType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
