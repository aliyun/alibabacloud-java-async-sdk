// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link DescribeGatewaySMBClientsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewaySMBClientsResponseBody</p>
 */
public class DescribeGatewaySMBClientsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ClientInfoList")
    private ClientInfoList clientInfoList;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeGatewaySMBClientsResponseBody(Builder builder) {
        this.clientInfoList = builder.clientInfoList;
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewaySMBClientsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientInfoList
     */
    public ClientInfoList getClientInfoList() {
        return this.clientInfoList;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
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

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private ClientInfoList clientInfoList; 
        private String code; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeGatewaySMBClientsResponseBody model) {
            this.clientInfoList = model.clientInfoList;
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * ClientInfoList.
         */
        public Builder clientInfoList(ClientInfoList clientInfoList) {
            this.clientInfoList = clientInfoList;
            return this;
        }

        /**
         * <p>The status code. A status code of 200 indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The request result description.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>89398CFB-4EB6-4C7E-BB3C-EF213A***</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li><p>true: Successful.</p>
         * </li>
         * <li><p>false: Failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of SMB clients.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeGatewaySMBClientsResponseBody build() {
            return new DescribeGatewaySMBClientsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeGatewaySMBClientsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewaySMBClientsResponseBody</p>
     */
    public static class ClientInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClientIpAddr")
        private String clientIpAddr;

        @com.aliyun.core.annotation.NameInMap("Group")
        private String group;

        @com.aliyun.core.annotation.NameInMap("ProtocolVersion")
        private String protocolVersion;

        @com.aliyun.core.annotation.NameInMap("Signing")
        private String signing;

        @com.aliyun.core.annotation.NameInMap("Username")
        private String username;

        private ClientInfo(Builder builder) {
            this.clientIpAddr = builder.clientIpAddr;
            this.group = builder.group;
            this.protocolVersion = builder.protocolVersion;
            this.signing = builder.signing;
            this.username = builder.username;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ClientInfo create() {
            return builder().build();
        }

        /**
         * @return clientIpAddr
         */
        public String getClientIpAddr() {
            return this.clientIpAddr;
        }

        /**
         * @return group
         */
        public String getGroup() {
            return this.group;
        }

        /**
         * @return protocolVersion
         */
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        /**
         * @return signing
         */
        public String getSigning() {
            return this.signing;
        }

        /**
         * @return username
         */
        public String getUsername() {
            return this.username;
        }

        public static final class Builder {
            private String clientIpAddr; 
            private String group; 
            private String protocolVersion; 
            private String signing; 
            private String username; 

            private Builder() {
            } 

            private Builder(ClientInfo model) {
                this.clientIpAddr = model.clientIpAddr;
                this.group = model.group;
                this.protocolVersion = model.protocolVersion;
                this.signing = model.signing;
                this.username = model.username;
            } 

            /**
             * ClientIpAddr.
             */
            public Builder clientIpAddr(String clientIpAddr) {
                this.clientIpAddr = clientIpAddr;
                return this;
            }

            /**
             * Group.
             */
            public Builder group(String group) {
                this.group = group;
                return this;
            }

            /**
             * ProtocolVersion.
             */
            public Builder protocolVersion(String protocolVersion) {
                this.protocolVersion = protocolVersion;
                return this;
            }

            /**
             * Signing.
             */
            public Builder signing(String signing) {
                this.signing = signing;
                return this;
            }

            /**
             * Username.
             */
            public Builder username(String username) {
                this.username = username;
                return this;
            }

            public ClientInfo build() {
                return new ClientInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeGatewaySMBClientsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewaySMBClientsResponseBody</p>
     */
    public static class ClientInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClientInfo")
        private java.util.List<ClientInfo> clientInfo;

        private ClientInfoList(Builder builder) {
            this.clientInfo = builder.clientInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ClientInfoList create() {
            return builder().build();
        }

        /**
         * @return clientInfo
         */
        public java.util.List<ClientInfo> getClientInfo() {
            return this.clientInfo;
        }

        public static final class Builder {
            private java.util.List<ClientInfo> clientInfo; 

            private Builder() {
            } 

            private Builder(ClientInfoList model) {
                this.clientInfo = model.clientInfo;
            } 

            /**
             * ClientInfo.
             */
            public Builder clientInfo(java.util.List<ClientInfo> clientInfo) {
                this.clientInfo = clientInfo;
                return this;
            }

            public ClientInfoList build() {
                return new ClientInfoList(this);
            } 

        } 

    }
}
