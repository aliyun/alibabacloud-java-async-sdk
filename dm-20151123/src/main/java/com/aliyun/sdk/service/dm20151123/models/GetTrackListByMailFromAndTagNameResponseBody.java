// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link GetTrackListByMailFromAndTagNameResponseBody} extends {@link TeaModel}
 *
 * <p>GetTrackListByMailFromAndTagNameResponseBody</p>
 */
public class GetTrackListByMailFromAndTagNameResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OffsetCreateTime")
    private String offsetCreateTime;

    @com.aliyun.core.annotation.NameInMap("OffsetCreateTimeDesc")
    private String offsetCreateTimeDesc;

    @com.aliyun.core.annotation.NameInMap("PageNo")
    private Integer pageNo;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    @com.aliyun.core.annotation.NameInMap("TotalPages")
    private String totalPages;

    @com.aliyun.core.annotation.NameInMap("TrackList")
    private TrackList trackList;

    private GetTrackListByMailFromAndTagNameResponseBody(Builder builder) {
        this.offsetCreateTime = builder.offsetCreateTime;
        this.offsetCreateTimeDesc = builder.offsetCreateTimeDesc;
        this.pageNo = builder.pageNo;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.total = builder.total;
        this.totalPages = builder.totalPages;
        this.trackList = builder.trackList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTrackListByMailFromAndTagNameResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return offsetCreateTime
     */
    public String getOffsetCreateTime() {
        return this.offsetCreateTime;
    }

    /**
     * @return offsetCreateTimeDesc
     */
    public String getOffsetCreateTimeDesc() {
        return this.offsetCreateTimeDesc;
    }

    /**
     * @return pageNo
     */
    public Integer getPageNo() {
        return this.pageNo;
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
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    /**
     * @return totalPages
     */
    public String getTotalPages() {
        return this.totalPages;
    }

    /**
     * @return trackList
     */
    public TrackList getTrackList() {
        return this.trackList;
    }

    public static final class Builder {
        private String offsetCreateTime; 
        private String offsetCreateTimeDesc; 
        private Integer pageNo; 
        private Integer pageSize; 
        private String requestId; 
        private Integer total; 
        private String totalPages; 
        private TrackList trackList; 

        private Builder() {
        } 

        private Builder(GetTrackListByMailFromAndTagNameResponseBody model) {
            this.offsetCreateTime = model.offsetCreateTime;
            this.offsetCreateTimeDesc = model.offsetCreateTimeDesc;
            this.pageNo = model.pageNo;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.total = model.total;
            this.totalPages = model.totalPages;
            this.trackList = model.trackList;
        } 

        /**
         * <p><strong>[Deprecated]</strong> Used for pagination. Do not set this parameter for the first query. For subsequent queries, set this parameter to the value of OffsetCreateTime in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p><strong>[Deprecated]</strong></p>
         */
        public Builder offsetCreateTime(String offsetCreateTime) {
            this.offsetCreateTime = offsetCreateTime;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p><strong>[Deprecated]</strong></p>
         */
        public Builder offsetCreateTimeDesc(String offsetCreateTimeDesc) {
            this.offsetCreateTimeDesc = offsetCreateTimeDesc;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>10A1AD70-E48E-476D-98D9-39BD92193837</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalPages(String totalPages) {
            this.totalPages = totalPages;
            return this;
        }

        /**
         * TrackList.
         */
        public Builder trackList(TrackList trackList) {
            this.trackList = trackList;
            return this;
        }

        public GetTrackListByMailFromAndTagNameResponseBody build() {
            return new GetTrackListByMailFromAndTagNameResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetTrackListByMailFromAndTagNameResponseBody} extends {@link TeaModel}
     *
     * <p>GetTrackListByMailFromAndTagNameResponseBody</p>
     */
    public static class Stat extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("RcptClickCount")
        private String rcptClickCount;

        @com.aliyun.core.annotation.NameInMap("RcptClickRate")
        private String rcptClickRate;

        @com.aliyun.core.annotation.NameInMap("RcptOpenCount")
        private String rcptOpenCount;

        @com.aliyun.core.annotation.NameInMap("RcptOpenRate")
        private String rcptOpenRate;

        @com.aliyun.core.annotation.NameInMap("RcptUniqueClickCount")
        private String rcptUniqueClickCount;

        @com.aliyun.core.annotation.NameInMap("RcptUniqueClickRate")
        private String rcptUniqueClickRate;

        @com.aliyun.core.annotation.NameInMap("RcptUniqueOpenCount")
        private String rcptUniqueOpenCount;

        @com.aliyun.core.annotation.NameInMap("RcptUniqueOpenRate")
        private String rcptUniqueOpenRate;

        @com.aliyun.core.annotation.NameInMap("TotalNumber")
        private String totalNumber;

        private Stat(Builder builder) {
            this.createTime = builder.createTime;
            this.rcptClickCount = builder.rcptClickCount;
            this.rcptClickRate = builder.rcptClickRate;
            this.rcptOpenCount = builder.rcptOpenCount;
            this.rcptOpenRate = builder.rcptOpenRate;
            this.rcptUniqueClickCount = builder.rcptUniqueClickCount;
            this.rcptUniqueClickRate = builder.rcptUniqueClickRate;
            this.rcptUniqueOpenCount = builder.rcptUniqueOpenCount;
            this.rcptUniqueOpenRate = builder.rcptUniqueOpenRate;
            this.totalNumber = builder.totalNumber;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Stat create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return rcptClickCount
         */
        public String getRcptClickCount() {
            return this.rcptClickCount;
        }

        /**
         * @return rcptClickRate
         */
        public String getRcptClickRate() {
            return this.rcptClickRate;
        }

        /**
         * @return rcptOpenCount
         */
        public String getRcptOpenCount() {
            return this.rcptOpenCount;
        }

        /**
         * @return rcptOpenRate
         */
        public String getRcptOpenRate() {
            return this.rcptOpenRate;
        }

        /**
         * @return rcptUniqueClickCount
         */
        public String getRcptUniqueClickCount() {
            return this.rcptUniqueClickCount;
        }

        /**
         * @return rcptUniqueClickRate
         */
        public String getRcptUniqueClickRate() {
            return this.rcptUniqueClickRate;
        }

        /**
         * @return rcptUniqueOpenCount
         */
        public String getRcptUniqueOpenCount() {
            return this.rcptUniqueOpenCount;
        }

        /**
         * @return rcptUniqueOpenRate
         */
        public String getRcptUniqueOpenRate() {
            return this.rcptUniqueOpenRate;
        }

        /**
         * @return totalNumber
         */
        public String getTotalNumber() {
            return this.totalNumber;
        }

        public static final class Builder {
            private String createTime; 
            private String rcptClickCount; 
            private String rcptClickRate; 
            private String rcptOpenCount; 
            private String rcptOpenRate; 
            private String rcptUniqueClickCount; 
            private String rcptUniqueClickRate; 
            private String rcptUniqueOpenCount; 
            private String rcptUniqueOpenRate; 
            private String totalNumber; 

            private Builder() {
            } 

            private Builder(Stat model) {
                this.createTime = model.createTime;
                this.rcptClickCount = model.rcptClickCount;
                this.rcptClickRate = model.rcptClickRate;
                this.rcptOpenCount = model.rcptOpenCount;
                this.rcptOpenRate = model.rcptOpenRate;
                this.rcptUniqueClickCount = model.rcptUniqueClickCount;
                this.rcptUniqueClickRate = model.rcptUniqueClickRate;
                this.rcptUniqueOpenCount = model.rcptUniqueOpenCount;
                this.rcptUniqueOpenRate = model.rcptUniqueOpenRate;
                this.totalNumber = model.totalNumber;
            } 

            /**
             * CreateTime.
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * RcptClickCount.
             */
            public Builder rcptClickCount(String rcptClickCount) {
                this.rcptClickCount = rcptClickCount;
                return this;
            }

            /**
             * RcptClickRate.
             */
            public Builder rcptClickRate(String rcptClickRate) {
                this.rcptClickRate = rcptClickRate;
                return this;
            }

            /**
             * RcptOpenCount.
             */
            public Builder rcptOpenCount(String rcptOpenCount) {
                this.rcptOpenCount = rcptOpenCount;
                return this;
            }

            /**
             * RcptOpenRate.
             */
            public Builder rcptOpenRate(String rcptOpenRate) {
                this.rcptOpenRate = rcptOpenRate;
                return this;
            }

            /**
             * RcptUniqueClickCount.
             */
            public Builder rcptUniqueClickCount(String rcptUniqueClickCount) {
                this.rcptUniqueClickCount = rcptUniqueClickCount;
                return this;
            }

            /**
             * RcptUniqueClickRate.
             */
            public Builder rcptUniqueClickRate(String rcptUniqueClickRate) {
                this.rcptUniqueClickRate = rcptUniqueClickRate;
                return this;
            }

            /**
             * RcptUniqueOpenCount.
             */
            public Builder rcptUniqueOpenCount(String rcptUniqueOpenCount) {
                this.rcptUniqueOpenCount = rcptUniqueOpenCount;
                return this;
            }

            /**
             * RcptUniqueOpenRate.
             */
            public Builder rcptUniqueOpenRate(String rcptUniqueOpenRate) {
                this.rcptUniqueOpenRate = rcptUniqueOpenRate;
                return this;
            }

            /**
             * TotalNumber.
             */
            public Builder totalNumber(String totalNumber) {
                this.totalNumber = totalNumber;
                return this;
            }

            public Stat build() {
                return new Stat(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTrackListByMailFromAndTagNameResponseBody} extends {@link TeaModel}
     *
     * <p>GetTrackListByMailFromAndTagNameResponseBody</p>
     */
    public static class TrackList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Stat")
        private java.util.List<Stat> stat;

        private TrackList(Builder builder) {
            this.stat = builder.stat;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TrackList create() {
            return builder().build();
        }

        /**
         * @return stat
         */
        public java.util.List<Stat> getStat() {
            return this.stat;
        }

        public static final class Builder {
            private java.util.List<Stat> stat; 

            private Builder() {
            } 

            private Builder(TrackList model) {
                this.stat = model.stat;
            } 

            /**
             * Stat.
             */
            public Builder stat(java.util.List<Stat> stat) {
                this.stat = stat;
                return this;
            }

            public TrackList build() {
                return new TrackList(this);
            } 

        } 

    }
}
