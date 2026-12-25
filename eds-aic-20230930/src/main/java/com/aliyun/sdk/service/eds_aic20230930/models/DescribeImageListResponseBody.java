// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_aic20230930.models;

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
 * {@link DescribeImageListResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeImageListResponseBody</p>
 */
public class DescribeImageListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeImageListResponseBody(Builder builder) {
        this.data = builder.data;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeImageListResponseBody create() {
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
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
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
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeImageListResponseBody model) {
            this.data = model.data;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The returned data.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The token that indicates the position to which the current call has read. An empty value indicates that all data has been read.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAV3MpHK1AP0pfERHZN5pu6l5V9uON****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>620740FF-492F-5956-B1BA-361E966C0269</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeImageListResponseBody build() {
            return new DescribeImageListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeImageListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeImageListResponseBody</p>
     */
    public static class ImageBizTags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private ImageBizTags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ImageBizTags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(ImageBizTags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>key1</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>value1</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public ImageBizTags build() {
                return new ImageBizTags(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeImageListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeImageListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliUid")
        private Long aliUid;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("ImageBizTags")
        private java.util.List<ImageBizTags> imageBizTags;

        @com.aliyun.core.annotation.NameInMap("ImageId")
        private String imageId;

        @com.aliyun.core.annotation.NameInMap("ImageName")
        private String imageName;

        @com.aliyun.core.annotation.NameInMap("ImageRegionDistributeMap")
        private java.util.Map<String, DataImageRegionDistributeMapValue> imageRegionDistributeMap;

        @com.aliyun.core.annotation.NameInMap("ImageRegionList")
        private java.util.List<String> imageRegionList;

        @com.aliyun.core.annotation.NameInMap("ImageSource")
        private String imageSource;

        @com.aliyun.core.annotation.NameInMap("ImageType")
        private String imageType;

        @com.aliyun.core.annotation.NameInMap("ImageVersion")
        private String imageVersion;

        @com.aliyun.core.annotation.NameInMap("Language")
        private String language;

        @com.aliyun.core.annotation.NameInMap("ReleaseTime")
        private String releaseTime;

        @com.aliyun.core.annotation.NameInMap("RenderingType")
        private String renderingType;

        @com.aliyun.core.annotation.NameInMap("SnapshotAssociated")
        private Boolean snapshotAssociated;

        @com.aliyun.core.annotation.NameInMap("SnapshotId")
        private String snapshotId;

        @com.aliyun.core.annotation.NameInMap("SnapshotSizeGb")
        private Integer snapshotSizeGb;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SystemType")
        private String systemType;

        private Data(Builder builder) {
            this.aliUid = builder.aliUid;
            this.description = builder.description;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.imageBizTags = builder.imageBizTags;
            this.imageId = builder.imageId;
            this.imageName = builder.imageName;
            this.imageRegionDistributeMap = builder.imageRegionDistributeMap;
            this.imageRegionList = builder.imageRegionList;
            this.imageSource = builder.imageSource;
            this.imageType = builder.imageType;
            this.imageVersion = builder.imageVersion;
            this.language = builder.language;
            this.releaseTime = builder.releaseTime;
            this.renderingType = builder.renderingType;
            this.snapshotAssociated = builder.snapshotAssociated;
            this.snapshotId = builder.snapshotId;
            this.snapshotSizeGb = builder.snapshotSizeGb;
            this.status = builder.status;
            this.systemType = builder.systemType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return aliUid
         */
        public Long getAliUid() {
            return this.aliUid;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return imageBizTags
         */
        public java.util.List<ImageBizTags> getImageBizTags() {
            return this.imageBizTags;
        }

        /**
         * @return imageId
         */
        public String getImageId() {
            return this.imageId;
        }

        /**
         * @return imageName
         */
        public String getImageName() {
            return this.imageName;
        }

        /**
         * @return imageRegionDistributeMap
         */
        public java.util.Map<String, DataImageRegionDistributeMapValue> getImageRegionDistributeMap() {
            return this.imageRegionDistributeMap;
        }

        /**
         * @return imageRegionList
         */
        public java.util.List<String> getImageRegionList() {
            return this.imageRegionList;
        }

        /**
         * @return imageSource
         */
        public String getImageSource() {
            return this.imageSource;
        }

        /**
         * @return imageType
         */
        public String getImageType() {
            return this.imageType;
        }

        /**
         * @return imageVersion
         */
        public String getImageVersion() {
            return this.imageVersion;
        }

        /**
         * @return language
         */
        public String getLanguage() {
            return this.language;
        }

        /**
         * @return releaseTime
         */
        public String getReleaseTime() {
            return this.releaseTime;
        }

        /**
         * @return renderingType
         */
        public String getRenderingType() {
            return this.renderingType;
        }

        /**
         * @return snapshotAssociated
         */
        public Boolean getSnapshotAssociated() {
            return this.snapshotAssociated;
        }

        /**
         * @return snapshotId
         */
        public String getSnapshotId() {
            return this.snapshotId;
        }

        /**
         * @return snapshotSizeGb
         */
        public Integer getSnapshotSizeGb() {
            return this.snapshotSizeGb;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return systemType
         */
        public String getSystemType() {
            return this.systemType;
        }

        public static final class Builder {
            private Long aliUid; 
            private String description; 
            private String gmtCreate; 
            private String gmtModified; 
            private java.util.List<ImageBizTags> imageBizTags; 
            private String imageId; 
            private String imageName; 
            private java.util.Map<String, DataImageRegionDistributeMapValue> imageRegionDistributeMap; 
            private java.util.List<String> imageRegionList; 
            private String imageSource; 
            private String imageType; 
            private String imageVersion; 
            private String language; 
            private String releaseTime; 
            private String renderingType; 
            private Boolean snapshotAssociated; 
            private String snapshotId; 
            private Integer snapshotSizeGb; 
            private String status; 
            private String systemType; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.aliUid = model.aliUid;
                this.description = model.description;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.imageBizTags = model.imageBizTags;
                this.imageId = model.imageId;
                this.imageName = model.imageName;
                this.imageRegionDistributeMap = model.imageRegionDistributeMap;
                this.imageRegionList = model.imageRegionList;
                this.imageSource = model.imageSource;
                this.imageType = model.imageType;
                this.imageVersion = model.imageVersion;
                this.language = model.language;
                this.releaseTime = model.releaseTime;
                this.renderingType = model.renderingType;
                this.snapshotAssociated = model.snapshotAssociated;
                this.snapshotId = model.snapshotId;
                this.snapshotSizeGb = model.snapshotSizeGb;
                this.status = model.status;
                this.systemType = model.systemType;
            } 

            /**
             * <p>The Alibaba Cloud account ID.</p>
             * 
             * <strong>example:</strong>
             * <p>117819727354****</p>
             */
            public Builder aliUid(Long aliUid) {
                this.aliUid = aliUid;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>description</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-02-01 10:56:36</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The modification time.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-02-01 10:56:36</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The array of tag objects.</p>
             */
            public Builder imageBizTags(java.util.List<ImageBizTags> imageBizTags) {
                this.imageBizTags = imageBizTags;
                return this;
            }

            /**
             * <p>The image ID.</p>
             * 
             * <strong>example:</strong>
             * <p>imgc-075cllfeuazh****</p>
             */
            public Builder imageId(String imageId) {
                this.imageId = imageId;
                return this;
            }

            /**
             * <p>The image name.</p>
             * 
             * <strong>example:</strong>
             * <p>IMAGE</p>
             */
            public Builder imageName(String imageName) {
                this.imageName = imageName;
                return this;
            }

            /**
             * <p>The image distribution region information. The key is the region and the value is the distribution information.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cn-hangzhou&quot;:{&quot;DistributeStatus&quot;:&quot;AVAILABLE&quot;,&quot;Progress&quot;:&quot;100%&quot;}}</p>
             */
            public Builder imageRegionDistributeMap(java.util.Map<String, DataImageRegionDistributeMapValue> imageRegionDistributeMap) {
                this.imageRegionDistributeMap = imageRegionDistributeMap;
                return this;
            }

            /**
             * <p>The list of available regions.</p>
             */
            public Builder imageRegionList(java.util.List<String> imageRegionList) {
                this.imageRegionList = imageRegionList;
                return this;
            }

            /**
             * <p>The image source: user creation, import, or push.</p>
             * 
             * <strong>example:</strong>
             * <p>User creation</p>
             */
            public Builder imageSource(String imageSource) {
                this.imageSource = imageSource;
                return this;
            }

            /**
             * <p>The image type.</p>
             * 
             * <strong>example:</strong>
             * <p>System</p>
             */
            public Builder imageType(String imageType) {
                this.imageType = imageType;
                return this;
            }

            /**
             * <p>The image version.</p>
             * 
             * <strong>example:</strong>
             * <p>20241204102337</p>
             */
            public Builder imageVersion(String imageVersion) {
                this.imageVersion = imageVersion;
                return this;
            }

            /**
             * <p>The language.</p>
             * 
             * <strong>example:</strong>
             * <p>zh</p>
             */
            public Builder language(String language) {
                this.language = language;
                return this;
            }

            /**
             * <p>The release time. The time format is YYYY-MM-DD HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-07-25 10:06:45</p>
             */
            public Builder releaseTime(String releaseTime) {
                this.releaseTime = releaseTime;
                return this;
            }

            /**
             * <p>The rendering type.</p>
             * 
             * <strong>example:</strong>
             * <p>CPU</p>
             */
            public Builder renderingType(String renderingType) {
                this.renderingType = renderingType;
                return this;
            }

            /**
             * <p>Indicates whether an available data cloud disk snapshot is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder snapshotAssociated(Boolean snapshotAssociated) {
                this.snapshotAssociated = snapshotAssociated;
                return this;
            }

            /**
             * <p>The centralized ID of the associated data cloud disk snapshot. This parameter is empty if no snapshot is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>s-bp1iw2kvmy0u63yaqq10</p>
             */
            public Builder snapshotId(String snapshotId) {
                this.snapshotId = snapshotId;
                return this;
            }

            /**
             * <p>The snapshot size (GB).</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder snapshotSizeGb(Integer snapshotSizeGb) {
                this.snapshotSizeGb = snapshotSizeGb;
                return this;
            }

            /**
             * <p>The image status.</p>
             * 
             * <strong>example:</strong>
             * <p>AVAILABLE</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The operating system type.</p>
             * 
             * <strong>example:</strong>
             * <p>Android 12</p>
             */
            public Builder systemType(String systemType) {
                this.systemType = systemType;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
