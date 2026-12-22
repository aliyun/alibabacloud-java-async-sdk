// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribePdnsUdpIpSegmentsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribePdnsUdpIpSegmentsResponseBody</p>
 */
public class DescribePdnsUdpIpSegmentsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("IpSegments")
    private java.util.List<IpSegments> ipSegments;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    @com.aliyun.core.annotation.NameInMap("TotalPages")
    private String totalPages;

    private DescribePdnsUdpIpSegmentsResponseBody(Builder builder) {
        this.ipSegments = builder.ipSegments;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
        this.totalPages = builder.totalPages;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePdnsUdpIpSegmentsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ipSegments
     */
    public java.util.List<IpSegments> getIpSegments() {
        return this.ipSegments;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return totalPages
     */
    public String getTotalPages() {
        return this.totalPages;
    }

    public static final class Builder {
        private java.util.List<IpSegments> ipSegments; 
        private Long pageNumber; 
        private Long pageSize; 
        private String requestId; 
        private Long totalCount; 
        private String totalPages; 

        private Builder() {
        } 

        private Builder(DescribePdnsUdpIpSegmentsResponseBody model) {
            this.ipSegments = model.ipSegments;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
            this.totalPages = model.totalPages;
        } 

        /**
         * <p>The list of IP address segments.</p>
         */
        public Builder ipSegments(java.util.List<IpSegments> ipSegments) {
            this.ipSegments = ipSegments;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalPages(String totalPages) {
            this.totalPages = totalPages;
            return this;
        }

        public DescribePdnsUdpIpSegmentsResponseBody build() {
            return new DescribePdnsUdpIpSegmentsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribePdnsUdpIpSegmentsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePdnsUdpIpSegmentsResponseBody</p>
     */
    public static class IpSegments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateDate")
        private String createDate;

        @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
        private Long createTimestamp;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("Mask")
        private Long mask;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("SecretKey")
        private String secretKey;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("UpdateDate")
        private String updateDate;

        private IpSegments(Builder builder) {
            this.createDate = builder.createDate;
            this.createTimestamp = builder.createTimestamp;
            this.id = builder.id;
            this.ip = builder.ip;
            this.mask = builder.mask;
            this.name = builder.name;
            this.secretKey = builder.secretKey;
            this.state = builder.state;
            this.updateDate = builder.updateDate;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpSegments create() {
            return builder().build();
        }

        /**
         * @return createDate
         */
        public String getCreateDate() {
            return this.createDate;
        }

        /**
         * @return createTimestamp
         */
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return mask
         */
        public Long getMask() {
            return this.mask;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return secretKey
         */
        public String getSecretKey() {
            return this.secretKey;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return updateDate
         */
        public String getUpdateDate() {
            return this.updateDate;
        }

        public static final class Builder {
            private String createDate; 
            private Long createTimestamp; 
            private String id; 
            private String ip; 
            private Long mask; 
            private String name; 
            private String secretKey; 
            private String state; 
            private String updateDate; 

            private Builder() {
            } 

            private Builder(IpSegments model) {
                this.createDate = model.createDate;
                this.createTimestamp = model.createTimestamp;
                this.id = model.id;
                this.ip = model.ip;
                this.mask = model.mask;
                this.name = model.name;
                this.secretKey = model.secretKey;
                this.state = model.state;
                this.updateDate = model.updateDate;
            } 

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-04-30 19:08:23</p>
             */
            public Builder createDate(String createDate) {
                this.createDate = createDate;
                return this;
            }

            /**
             * <p>The creation UNIX timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1718092411000</p>
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * <p>The record ID.</p>
             * 
             * <strong>example:</strong>
             * <p>210910498000011</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>39.165.97.159</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The subnet mask.</p>
             * 
             * <strong>example:</strong>
             * <p>MD5</p>
             */
            public Builder mask(Long mask) {
                this.mask = mask;
                return this;
            }

            /**
             * <p>The name of the IP address segment.</p>
             * 
             * <strong>example:</strong>
             * <p>ali</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The SecretKey for the UDP access IP address segment configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>5cpxVpnSA-whK0lZzdfVJg</p>
             */
            public Builder secretKey(String secretKey) {
                this.secretKey = secretKey;
                return this;
            }

            /**
             * <p>The status of the IP address segment. Valid values:</p>
             * <ul>
             * <li><strong>active</strong>: active.</li>
             * <li><strong>inuse</strong>: in use.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>finacialLocked</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The update time.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-05-30 20:08:23</p>
             */
            public Builder updateDate(String updateDate) {
                this.updateDate = updateDate;
                return this;
            }

            public IpSegments build() {
                return new IpSegments(this);
            } 

        } 

    }
}
