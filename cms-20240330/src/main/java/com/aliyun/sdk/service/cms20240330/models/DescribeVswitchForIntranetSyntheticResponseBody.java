// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DescribeVswitchForIntranetSyntheticResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeVswitchForIntranetSyntheticResponseBody</p>
 */
public class DescribeVswitchForIntranetSyntheticResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Long totalCount;

    @com.aliyun.core.annotation.NameInMap("vswitches")
    private java.util.List<Vswitches> vswitches;

    private DescribeVswitchForIntranetSyntheticResponseBody(Builder builder) {
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
        this.vswitches = builder.vswitches;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeVswitchForIntranetSyntheticResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return vswitches
     */
    public java.util.List<Vswitches> getVswitches() {
        return this.vswitches;
    }

    public static final class Builder {
        private String message; 
        private Long pageNumber; 
        private Long pageSize; 
        private String requestId; 
        private Boolean success; 
        private Long totalCount; 
        private java.util.List<Vswitches> vswitches; 

        private Builder() {
        } 

        private Builder(DescribeVswitchForIntranetSyntheticResponseBody model) {
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
            this.vswitches = model.vswitches;
        } 

        /**
         * <p>The message returned by the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number of the query result. If <code>queryAll=true</code> and pagination information is returned, the value is 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page in a paged query. If <code>queryAll=true</code>, this value indicates the number of vSwitches returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>12A3B45C-D67E-48F9-A012-3456789BCD01</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The processing status returned by the API operation. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of vSwitches that meet the query conditions. If <code>queryAll=true</code>, this value indicates the number of vSwitches returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The list of vSwitches that meet the query conditions. Each item includes the vSwitch ID, name, zone, and internal network probing availability status.</p>
         */
        public Builder vswitches(java.util.List<Vswitches> vswitches) {
            this.vswitches = vswitches;
            return this;
        }

        public DescribeVswitchForIntranetSyntheticResponseBody build() {
            return new DescribeVswitchForIntranetSyntheticResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeVswitchForIntranetSyntheticResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeVswitchForIntranetSyntheticResponseBody</p>
     */
    public static class Vswitches extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("available")
        private Boolean available;

        @com.aliyun.core.annotation.NameInMap("vswitchId")
        private String vswitchId;

        @com.aliyun.core.annotation.NameInMap("vswitchName")
        private String vswitchName;

        @com.aliyun.core.annotation.NameInMap("zoneId")
        private String zoneId;

        private Vswitches(Builder builder) {
            this.available = builder.available;
            this.vswitchId = builder.vswitchId;
            this.vswitchName = builder.vswitchName;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Vswitches create() {
            return builder().build();
        }

        /**
         * @return available
         */
        public Boolean getAvailable() {
            return this.available;
        }

        /**
         * @return vswitchId
         */
        public String getVswitchId() {
            return this.vswitchId;
        }

        /**
         * @return vswitchName
         */
        public String getVswitchName() {
            return this.vswitchName;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private Boolean available; 
            private String vswitchId; 
            private String vswitchName; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Vswitches model) {
                this.available = model.available;
                this.vswitchId = model.vswitchId;
                this.vswitchName = model.vswitchName;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>Indicates whether the zone where the vSwitch resides supports internal network probing. A value of <code>true</code> indicates that internal network probing is supported, and a value of <code>false</code> indicates that internal network probing is not supported.</p>
             */
            public Builder available(Boolean available) {
                this.available = available;
                return this;
            }

            /**
             * <p>The ID of the vSwitch.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-25bcdxs7pv1****</p>
             */
            public Builder vswitchId(String vswitchId) {
                this.vswitchId = vswitchId;
                return this;
            }

            /**
             * <p>The name of the vSwitch.</p>
             * 
             * <strong>example:</strong>
             * <p>vSwitch</p>
             */
            public Builder vswitchName(String vswitchName) {
                this.vswitchName = vswitchName;
                return this;
            }

            /**
             * <p>The ID of the zone where the vSwitch resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-d</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Vswitches build() {
                return new Vswitches(this);
            } 

        } 

    }
}
