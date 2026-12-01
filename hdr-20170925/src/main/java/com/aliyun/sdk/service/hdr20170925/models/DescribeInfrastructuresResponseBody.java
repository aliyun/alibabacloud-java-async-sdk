// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeInfrastructuresResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeInfrastructuresResponseBody</p>
 */
public class DescribeInfrastructuresResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Infrastructures")
    private Infrastructures infrastructures;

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

    private DescribeInfrastructuresResponseBody(Builder builder) {
        this.code = builder.code;
        this.infrastructures = builder.infrastructures;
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

    public static DescribeInfrastructuresResponseBody create() {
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
     * @return infrastructures
     */
    public Infrastructures getInfrastructures() {
        return this.infrastructures;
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
        private String code; 
        private Infrastructures infrastructures; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeInfrastructuresResponseBody model) {
            this.code = model.code;
            this.infrastructures = model.infrastructures;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Infrastructures.
         */
        public Builder infrastructures(Infrastructures infrastructures) {
            this.infrastructures = infrastructures;
            return this;
        }

        /**
         * <p>The error message.</p>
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
         * <p>2</p>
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
         * <p>32AC7E7F-5484-548D-8D3F-905238B75080</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeInfrastructuresResponseBody build() {
            return new DescribeInfrastructuresResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeInfrastructuresResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInfrastructuresResponseBody</p>
     */
    public static class Infrastructure extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Errno")
        private String errno;

        @com.aliyun.core.annotation.NameInMap("InfrastructureId")
        private String infrastructureId;

        @com.aliyun.core.annotation.NameInMap("IpAddress")
        private String ipAddress;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Infrastructure(Builder builder) {
            this.errno = builder.errno;
            this.infrastructureId = builder.infrastructureId;
            this.ipAddress = builder.ipAddress;
            this.name = builder.name;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Infrastructure create() {
            return builder().build();
        }

        /**
         * @return errno
         */
        public String getErrno() {
            return this.errno;
        }

        /**
         * @return infrastructureId
         */
        public String getInfrastructureId() {
            return this.infrastructureId;
        }

        /**
         * @return ipAddress
         */
        public String getIpAddress() {
            return this.ipAddress;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String errno; 
            private String infrastructureId; 
            private String ipAddress; 
            private String name; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(Infrastructure model) {
                this.errno = model.errno;
                this.infrastructureId = model.infrastructureId;
                this.ipAddress = model.ipAddress;
                this.name = model.name;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * Errno.
             */
            public Builder errno(String errno) {
                this.errno = errno;
                return this;
            }

            /**
             * InfrastructureId.
             */
            public Builder infrastructureId(String infrastructureId) {
                this.infrastructureId = infrastructureId;
                return this;
            }

            /**
             * IpAddress.
             */
            public Builder ipAddress(String ipAddress) {
                this.ipAddress = ipAddress;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * Type.
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Infrastructure build() {
                return new Infrastructure(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInfrastructuresResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInfrastructuresResponseBody</p>
     */
    public static class Infrastructures extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("infrastructure")
        private java.util.List<Infrastructure> infrastructure;

        private Infrastructures(Builder builder) {
            this.infrastructure = builder.infrastructure;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Infrastructures create() {
            return builder().build();
        }

        /**
         * @return infrastructure
         */
        public java.util.List<Infrastructure> getInfrastructure() {
            return this.infrastructure;
        }

        public static final class Builder {
            private java.util.List<Infrastructure> infrastructure; 

            private Builder() {
            } 

            private Builder(Infrastructures model) {
                this.infrastructure = model.infrastructure;
            } 

            /**
             * infrastructure.
             */
            public Builder infrastructure(java.util.List<Infrastructure> infrastructure) {
                this.infrastructure = infrastructure;
                return this;
            }

            public Infrastructures build() {
                return new Infrastructures(this);
            } 

        } 

    }
}
