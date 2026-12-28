// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListOssScanConfigResponseBody} extends {@link TeaModel}
 *
 * <p>ListOssScanConfigResponseBody</p>
 */
public class ListOssScanConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListOssScanConfigResponseBody(Builder builder) {
        this.data = builder.data;
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListOssScanConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private PageInfo pageInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListOssScanConfigResponseBody model) {
            this.data = model.data;
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The returned data.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The pagination information.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>E10BAF1C-A6C5-51E2-866C-76D5922E****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListOssScanConfigResponseBody build() {
            return new ListOssScanConfigResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListOssScanConfigResponseBody} extends {@link TeaModel}
     *
     * <p>ListOssScanConfigResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllKeyPrefix")
        private Boolean allKeyPrefix;

        @com.aliyun.core.annotation.NameInMap("AutoAdd")
        private Integer autoAdd;

        @com.aliyun.core.annotation.NameInMap("AutoAddConfigName")
        private String autoAddConfigName;

        @com.aliyun.core.annotation.NameInMap("BucketCount")
        private Integer bucketCount;

        @com.aliyun.core.annotation.NameInMap("BucketNameList")
        private java.util.List<String> bucketNameList;

        @com.aliyun.core.annotation.NameInMap("DecompressMaxFileCount")
        private Integer decompressMaxFileCount;

        @com.aliyun.core.annotation.NameInMap("DecompressMaxLayer")
        private Integer decompressMaxLayer;

        @com.aliyun.core.annotation.NameInMap("DecryptionList")
        private java.util.List<String> decryptionList;

        @com.aliyun.core.annotation.NameInMap("Enable")
        private Integer enable;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("KeyPrefixList")
        private java.util.List<String> keyPrefixList;

        @com.aliyun.core.annotation.NameInMap("KeySuffixList")
        private java.util.List<String> keySuffixList;

        @com.aliyun.core.annotation.NameInMap("LastModifiedStartTime")
        private Long lastModifiedStartTime;

        @com.aliyun.core.annotation.NameInMap("LastUpdateTime")
        private Long lastUpdateTime;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RealTimeIncr")
        private Boolean realTimeIncr;

        @com.aliyun.core.annotation.NameInMap("ScanDayList")
        private java.util.List<Integer> scanDayList;

        @com.aliyun.core.annotation.NameInMap("Source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        private Data(Builder builder) {
            this.allKeyPrefix = builder.allKeyPrefix;
            this.autoAdd = builder.autoAdd;
            this.autoAddConfigName = builder.autoAddConfigName;
            this.bucketCount = builder.bucketCount;
            this.bucketNameList = builder.bucketNameList;
            this.decompressMaxFileCount = builder.decompressMaxFileCount;
            this.decompressMaxLayer = builder.decompressMaxLayer;
            this.decryptionList = builder.decryptionList;
            this.enable = builder.enable;
            this.endTime = builder.endTime;
            this.id = builder.id;
            this.keyPrefixList = builder.keyPrefixList;
            this.keySuffixList = builder.keySuffixList;
            this.lastModifiedStartTime = builder.lastModifiedStartTime;
            this.lastUpdateTime = builder.lastUpdateTime;
            this.name = builder.name;
            this.realTimeIncr = builder.realTimeIncr;
            this.scanDayList = builder.scanDayList;
            this.source = builder.source;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return allKeyPrefix
         */
        public Boolean getAllKeyPrefix() {
            return this.allKeyPrefix;
        }

        /**
         * @return autoAdd
         */
        public Integer getAutoAdd() {
            return this.autoAdd;
        }

        /**
         * @return autoAddConfigName
         */
        public String getAutoAddConfigName() {
            return this.autoAddConfigName;
        }

        /**
         * @return bucketCount
         */
        public Integer getBucketCount() {
            return this.bucketCount;
        }

        /**
         * @return bucketNameList
         */
        public java.util.List<String> getBucketNameList() {
            return this.bucketNameList;
        }

        /**
         * @return decompressMaxFileCount
         */
        public Integer getDecompressMaxFileCount() {
            return this.decompressMaxFileCount;
        }

        /**
         * @return decompressMaxLayer
         */
        public Integer getDecompressMaxLayer() {
            return this.decompressMaxLayer;
        }

        /**
         * @return decryptionList
         */
        public java.util.List<String> getDecryptionList() {
            return this.decryptionList;
        }

        /**
         * @return enable
         */
        public Integer getEnable() {
            return this.enable;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return keyPrefixList
         */
        public java.util.List<String> getKeyPrefixList() {
            return this.keyPrefixList;
        }

        /**
         * @return keySuffixList
         */
        public java.util.List<String> getKeySuffixList() {
            return this.keySuffixList;
        }

        /**
         * @return lastModifiedStartTime
         */
        public Long getLastModifiedStartTime() {
            return this.lastModifiedStartTime;
        }

        /**
         * @return lastUpdateTime
         */
        public Long getLastUpdateTime() {
            return this.lastUpdateTime;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return realTimeIncr
         */
        public Boolean getRealTimeIncr() {
            return this.realTimeIncr;
        }

        /**
         * @return scanDayList
         */
        public java.util.List<Integer> getScanDayList() {
            return this.scanDayList;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private Boolean allKeyPrefix; 
            private Integer autoAdd; 
            private String autoAddConfigName; 
            private Integer bucketCount; 
            private java.util.List<String> bucketNameList; 
            private Integer decompressMaxFileCount; 
            private Integer decompressMaxLayer; 
            private java.util.List<String> decryptionList; 
            private Integer enable; 
            private String endTime; 
            private Long id; 
            private java.util.List<String> keyPrefixList; 
            private java.util.List<String> keySuffixList; 
            private Long lastModifiedStartTime; 
            private Long lastUpdateTime; 
            private String name; 
            private Boolean realTimeIncr; 
            private java.util.List<Integer> scanDayList; 
            private String source; 
            private String startTime; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.allKeyPrefix = model.allKeyPrefix;
                this.autoAdd = model.autoAdd;
                this.autoAddConfigName = model.autoAddConfigName;
                this.bucketCount = model.bucketCount;
                this.bucketNameList = model.bucketNameList;
                this.decompressMaxFileCount = model.decompressMaxFileCount;
                this.decompressMaxLayer = model.decompressMaxLayer;
                this.decryptionList = model.decryptionList;
                this.enable = model.enable;
                this.endTime = model.endTime;
                this.id = model.id;
                this.keyPrefixList = model.keyPrefixList;
                this.keySuffixList = model.keySuffixList;
                this.lastModifiedStartTime = model.lastModifiedStartTime;
                this.lastUpdateTime = model.lastUpdateTime;
                this.name = model.name;
                this.realTimeIncr = model.realTimeIncr;
                this.scanDayList = model.scanDayList;
                this.source = model.source;
                this.startTime = model.startTime;
            } 

            /**
             * <p>Specifies whether to match all prefixes.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder allKeyPrefix(Boolean allKeyPrefix) {
                this.allKeyPrefix = allKeyPrefix;
                return this;
            }

            /**
             * <p>Specifies whether to automatically add new buckets to the scan policy. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Disabled.</li>
             * <li><strong>1</strong>: Enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder autoAdd(Integer autoAdd) {
                this.autoAdd = autoAdd;
                return this;
            }

            /**
             * <p>The configuration name used when automatically adding buckets.</p>
             * 
             * <strong>example:</strong>
             * <p>sas-oss-scan-demo</p>
             */
            public Builder autoAddConfigName(String autoAddConfigName) {
                this.autoAddConfigName = autoAddConfigName;
                return this;
            }

            /**
             * <p>The number of buckets.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder bucketCount(Integer bucketCount) {
                this.bucketCount = bucketCount;
                return this;
            }

            /**
             * <p>The list of bucket names.</p>
             */
            public Builder bucketNameList(java.util.List<String> bucketNameList) {
                this.bucketNameList = bucketNameList;
                return this;
            }

            /**
             * <p>The maximum number of files to decompress. The minimum value is 1 and the maximum value is 1000. If the number of files exceeds the maximum value, the decompression stops, but the scan of the decompressed files is not affected.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder decompressMaxFileCount(Integer decompressMaxFileCount) {
                this.decompressMaxFileCount = decompressMaxFileCount;
                return this;
            }

            /**
             * <p>The maximum number of decompression layers for nested compressed files. The minimum value is 1 and the maximum value is 5. If the number of layers exceeds the maximum value, the decompression stops, but the scan of the decompressed files is not affected.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder decompressMaxLayer(Integer decompressMaxLayer) {
                this.decompressMaxLayer = decompressMaxLayer;
                return this;
            }

            /**
             * <p>The list of decryption types.</p>
             */
            public Builder decryptionList(java.util.List<String> decryptionList) {
                this.decryptionList = decryptionList;
                return this;
            }

            /**
             * <p>Specifies whether the configuration is enabled. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Enabled.</li>
             * <li><strong>0</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder enable(Integer enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>The end time of the scan, in the HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>06:00:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The configuration ID.</p>
             * 
             * <strong>example:</strong>
             * <p>443496</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The list of file directories to scan.</p>
             */
            public Builder keyPrefixList(java.util.List<String> keyPrefixList) {
                this.keyPrefixList = keyPrefixList;
                return this;
            }

            /**
             * <p>The list of file name extensions to scan.</p>
             */
            public Builder keySuffixList(java.util.List<String> keySuffixList) {
                this.keySuffixList = keySuffixList;
                return this;
            }

            /**
             * <p>The start timestamp used to filter files by last modification time. Only files modified after this timestamp are scanned. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1724301769834</p>
             */
            public Builder lastModifiedStartTime(Long lastModifiedStartTime) {
                this.lastModifiedStartTime = lastModifiedStartTime;
                return this;
            }

            /**
             * <p>The timestamp of the last update.</p>
             * 
             * <strong>example:</strong>
             * <p>1698388233883</p>
             */
            public Builder lastUpdateTime(Long lastUpdateTime) {
                this.lastUpdateTime = lastUpdateTime;
                return this;
            }

            /**
             * <p>The configuration name.</p>
             * 
             * <strong>example:</strong>
             * <p>test****</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether to enable real-time incremental scanning. If this parameter is set to true, the ScanDayList, StartTime, and EndTime parameters do not take effect.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder realTimeIncr(Boolean realTimeIncr) {
                this.realTimeIncr = realTimeIncr;
                return this;
            }

            /**
             * <p>The days of the week to perform scans, represented by numbers.</p>
             */
            public Builder scanDayList(java.util.List<Integer> scanDayList) {
                this.scanDayList = scanDayList;
                return this;
            }

            /**
             * <p>The business source. Valid values:</p>
             * <ul>
             * <li><strong>OSS</strong>: OSS.</li>
             * <li><strong>NAS</strong>: NAS.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The start time of the scan, in the HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>00:00:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListOssScanConfigResponseBody} extends {@link TeaModel}
     *
     * <p>ListOssScanConfigResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer currentPage; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The page number of the current page in a paging query.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The maximum number of entries returned per page in a paging query.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
}
