// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20190315.models;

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
 * {@link DescribeDBClusterSpaceSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDBClusterSpaceSummaryResponseBody</p>
 */
public class DescribeDBClusterSpaceSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeDBClusterSpaceSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDBClusterSpaceSummaryResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeDBClusterSpaceSummaryResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>25B56BC7-4978-40B3-9E48-4B7067******</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeDBClusterSpaceSummaryResponseBody build() {
            return new DescribeDBClusterSpaceSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDBClusterSpaceSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBClusterSpaceSummaryResponseBody</p>
     */
    public static class ColdData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataSize")
        private Long dataSize;

        @com.aliyun.core.annotation.NameInMap("IndexSize")
        private Long indexSize;

        @com.aliyun.core.annotation.NameInMap("OtherSize")
        private Long otherSize;

        @com.aliyun.core.annotation.NameInMap("PrimaryKeyIndexSize")
        private Long primaryKeyIndexSize;

        @com.aliyun.core.annotation.NameInMap("TotalSize")
        private Long totalSize;

        private ColdData(Builder builder) {
            this.dataSize = builder.dataSize;
            this.indexSize = builder.indexSize;
            this.otherSize = builder.otherSize;
            this.primaryKeyIndexSize = builder.primaryKeyIndexSize;
            this.totalSize = builder.totalSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ColdData create() {
            return builder().build();
        }

        /**
         * @return dataSize
         */
        public Long getDataSize() {
            return this.dataSize;
        }

        /**
         * @return indexSize
         */
        public Long getIndexSize() {
            return this.indexSize;
        }

        /**
         * @return otherSize
         */
        public Long getOtherSize() {
            return this.otherSize;
        }

        /**
         * @return primaryKeyIndexSize
         */
        public Long getPrimaryKeyIndexSize() {
            return this.primaryKeyIndexSize;
        }

        /**
         * @return totalSize
         */
        public Long getTotalSize() {
            return this.totalSize;
        }

        public static final class Builder {
            private Long dataSize; 
            private Long indexSize; 
            private Long otherSize; 
            private Long primaryKeyIndexSize; 
            private Long totalSize; 

            private Builder() {
            } 

            private Builder(ColdData model) {
                this.dataSize = model.dataSize;
                this.indexSize = model.indexSize;
                this.otherSize = model.otherSize;
                this.primaryKeyIndexSize = model.primaryKeyIndexSize;
                this.totalSize = model.totalSize;
            } 

            /**
             * <p>The data volume of table records. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder dataSize(Long dataSize) {
                this.dataSize = dataSize;
                return this;
            }

            /**
             * <p>The data volume of regular indexes. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder indexSize(Long indexSize) {
                this.indexSize = indexSize;
                return this;
            }

            /**
             * <p>The volume of other data. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder otherSize(Long otherSize) {
                this.otherSize = otherSize;
                return this;
            }

            /**
             * <p>The data volume of primary key indexes. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder primaryKeyIndexSize(Long primaryKeyIndexSize) {
                this.primaryKeyIndexSize = primaryKeyIndexSize;
                return this;
            }

            /**
             * <p>The total cold data volume. Unit: bytes.</p>
             * <blockquote>
             * <p>Calculation formula: Total cold data volume = Table record data volume + Regular index data volume + Primary key index data volume + Others.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>4194304</p>
             */
            public Builder totalSize(Long totalSize) {
                this.totalSize = totalSize;
                return this;
            }

            public ColdData build() {
                return new ColdData(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDBClusterSpaceSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBClusterSpaceSummaryResponseBody</p>
     */
    public static class DataGrowth extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DayGrowth")
        private Long dayGrowth;

        @com.aliyun.core.annotation.NameInMap("WeekGrowth")
        private Long weekGrowth;

        private DataGrowth(Builder builder) {
            this.dayGrowth = builder.dayGrowth;
            this.weekGrowth = builder.weekGrowth;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataGrowth create() {
            return builder().build();
        }

        /**
         * @return dayGrowth
         */
        public Long getDayGrowth() {
            return this.dayGrowth;
        }

        /**
         * @return weekGrowth
         */
        public Long getWeekGrowth() {
            return this.weekGrowth;
        }

        public static final class Builder {
            private Long dayGrowth; 
            private Long weekGrowth; 

            private Builder() {
            } 

            private Builder(DataGrowth model) {
                this.dayGrowth = model.dayGrowth;
                this.weekGrowth = model.weekGrowth;
            } 

            /**
             * <p>The data growth over the past day. Unit: bytes.</p>
             * <blockquote>
             * <p>Calculation formula: Data growth over the past day = Current total data volume - Total data volume 1 day ago.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder dayGrowth(Long dayGrowth) {
                this.dayGrowth = dayGrowth;
                return this;
            }

            /**
             * <p>The average daily data growth over the past 7 days. Unit: bytes.</p>
             * <blockquote>
             * <p>Calculation formula: Average daily data growth over the past 7 days = (Current total data volume - Total data volume 7 days ago) / 7.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder weekGrowth(Long weekGrowth) {
                this.weekGrowth = weekGrowth;
                return this;
            }

            public DataGrowth build() {
                return new DataGrowth(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDBClusterSpaceSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBClusterSpaceSummaryResponseBody</p>
     */
    public static class HotData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataSize")
        private Long dataSize;

        @com.aliyun.core.annotation.NameInMap("IndexSize")
        private Long indexSize;

        @com.aliyun.core.annotation.NameInMap("OtherSize")
        private Long otherSize;

        @com.aliyun.core.annotation.NameInMap("PrimaryKeyIndexSize")
        private Long primaryKeyIndexSize;

        @com.aliyun.core.annotation.NameInMap("TotalSize")
        private Long totalSize;

        private HotData(Builder builder) {
            this.dataSize = builder.dataSize;
            this.indexSize = builder.indexSize;
            this.otherSize = builder.otherSize;
            this.primaryKeyIndexSize = builder.primaryKeyIndexSize;
            this.totalSize = builder.totalSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HotData create() {
            return builder().build();
        }

        /**
         * @return dataSize
         */
        public Long getDataSize() {
            return this.dataSize;
        }

        /**
         * @return indexSize
         */
        public Long getIndexSize() {
            return this.indexSize;
        }

        /**
         * @return otherSize
         */
        public Long getOtherSize() {
            return this.otherSize;
        }

        /**
         * @return primaryKeyIndexSize
         */
        public Long getPrimaryKeyIndexSize() {
            return this.primaryKeyIndexSize;
        }

        /**
         * @return totalSize
         */
        public Long getTotalSize() {
            return this.totalSize;
        }

        public static final class Builder {
            private Long dataSize; 
            private Long indexSize; 
            private Long otherSize; 
            private Long primaryKeyIndexSize; 
            private Long totalSize; 

            private Builder() {
            } 

            private Builder(HotData model) {
                this.dataSize = model.dataSize;
                this.indexSize = model.indexSize;
                this.otherSize = model.otherSize;
                this.primaryKeyIndexSize = model.primaryKeyIndexSize;
                this.totalSize = model.totalSize;
            } 

            /**
             * <p>The data volume of table records. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder dataSize(Long dataSize) {
                this.dataSize = dataSize;
                return this;
            }

            /**
             * <p>The data volume of regular indexes. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder indexSize(Long indexSize) {
                this.indexSize = indexSize;
                return this;
            }

            /**
             * <p>The volume of other data. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder otherSize(Long otherSize) {
                this.otherSize = otherSize;
                return this;
            }

            /**
             * <p>The data volume of primary key indexes. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder primaryKeyIndexSize(Long primaryKeyIndexSize) {
                this.primaryKeyIndexSize = primaryKeyIndexSize;
                return this;
            }

            /**
             * <p>The total hot data volume. Unit: bytes.</p>
             * <blockquote>
             * <p>Calculation formula: Total hot data volume = Table record data volume + Regular index data volume + Primary key index data volume + Others.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>4194304</p>
             */
            public Builder totalSize(Long totalSize) {
                this.totalSize = totalSize;
                return this;
            }

            public HotData build() {
                return new HotData(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDBClusterSpaceSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBClusterSpaceSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ColdData")
        private ColdData coldData;

        @com.aliyun.core.annotation.NameInMap("DataGrowth")
        private DataGrowth dataGrowth;

        @com.aliyun.core.annotation.NameInMap("HotData")
        private HotData hotData;

        @com.aliyun.core.annotation.NameInMap("TotalSize")
        private String totalSize;

        private Data(Builder builder) {
            this.coldData = builder.coldData;
            this.dataGrowth = builder.dataGrowth;
            this.hotData = builder.hotData;
            this.totalSize = builder.totalSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return coldData
         */
        public ColdData getColdData() {
            return this.coldData;
        }

        /**
         * @return dataGrowth
         */
        public DataGrowth getDataGrowth() {
            return this.dataGrowth;
        }

        /**
         * @return hotData
         */
        public HotData getHotData() {
            return this.hotData;
        }

        /**
         * @return totalSize
         */
        public String getTotalSize() {
            return this.totalSize;
        }

        public static final class Builder {
            private ColdData coldData; 
            private DataGrowth dataGrowth; 
            private HotData hotData; 
            private String totalSize; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.coldData = model.coldData;
                this.dataGrowth = model.dataGrowth;
                this.hotData = model.hotData;
                this.totalSize = model.totalSize;
            } 

            /**
             * <p>The cold data.</p>
             */
            public Builder coldData(ColdData coldData) {
                this.coldData = coldData;
                return this;
            }

            /**
             * <p>The data growth.</p>
             */
            public Builder dataGrowth(DataGrowth dataGrowth) {
                this.dataGrowth = dataGrowth;
                return this;
            }

            /**
             * <p>The hot data.</p>
             */
            public Builder hotData(HotData hotData) {
                this.hotData = hotData;
                return this;
            }

            /**
             * <p>The total data volume. Unit: bytes.</p>
             * <blockquote>
             * <p>Calculation formula: Total data volume = Total hot data volume + Total cold data volume.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>8388608</p>
             */
            public Builder totalSize(String totalSize) {
                this.totalSize = totalSize;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
