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
 * {@link DescribeSitePairResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSitePairResponseBody</p>
 */
public class DescribeSitePairResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CreatedTime")
    private Long createdTime;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PrimarySiteId")
    private String primarySiteId;

    @com.aliyun.core.annotation.NameInMap("PrimarySiteName")
    private String primarySiteName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecondarySiteId")
    private String secondarySiteId;

    @com.aliyun.core.annotation.NameInMap("SecondarySiteName")
    private String secondarySiteName;

    @com.aliyun.core.annotation.NameInMap("SitePairId")
    private String sitePairId;

    @com.aliyun.core.annotation.NameInMap("SitePairType")
    private String sitePairType;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Version")
    private String version;

    private DescribeSitePairResponseBody(Builder builder) {
        this.code = builder.code;
        this.createdTime = builder.createdTime;
        this.message = builder.message;
        this.primarySiteId = builder.primarySiteId;
        this.primarySiteName = builder.primarySiteName;
        this.requestId = builder.requestId;
        this.secondarySiteId = builder.secondarySiteId;
        this.secondarySiteName = builder.secondarySiteName;
        this.sitePairId = builder.sitePairId;
        this.sitePairType = builder.sitePairType;
        this.success = builder.success;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSitePairResponseBody create() {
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
     * @return createdTime
     */
    public Long getCreatedTime() {
        return this.createdTime;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return primarySiteId
     */
    public String getPrimarySiteId() {
        return this.primarySiteId;
    }

    /**
     * @return primarySiteName
     */
    public String getPrimarySiteName() {
        return this.primarySiteName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return secondarySiteId
     */
    public String getSecondarySiteId() {
        return this.secondarySiteId;
    }

    /**
     * @return secondarySiteName
     */
    public String getSecondarySiteName() {
        return this.secondarySiteName;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    /**
     * @return sitePairType
     */
    public String getSitePairType() {
        return this.sitePairType;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return version
     */
    public String getVersion() {
        return this.version;
    }

    public static final class Builder {
        private String code; 
        private Long createdTime; 
        private String message; 
        private String primarySiteId; 
        private String primarySiteName; 
        private String requestId; 
        private String secondarySiteId; 
        private String secondarySiteName; 
        private String sitePairId; 
        private String sitePairType; 
        private Boolean success; 
        private String version; 

        private Builder() {
        } 

        private Builder(DescribeSitePairResponseBody model) {
            this.code = model.code;
            this.createdTime = model.createdTime;
            this.message = model.message;
            this.primarySiteId = model.primarySiteId;
            this.primarySiteName = model.primarySiteName;
            this.requestId = model.requestId;
            this.secondarySiteId = model.secondarySiteId;
            this.secondarySiteName = model.secondarySiteName;
            this.sitePairId = model.sitePairId;
            this.sitePairType = model.sitePairType;
            this.success = model.success;
            this.version = model.version;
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
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1637293095</p>
         */
        public Builder createdTime(Long createdTime) {
            this.createdTime = createdTime;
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
         * <p>The primary site ID.</p>
         * 
         * <strong>example:</strong>
         * <p>si-0001jntih0phb0i2w1ya</p>
         */
        public Builder primarySiteId(String primarySiteId) {
            this.primarySiteId = primarySiteId;
            return this;
        }

        /**
         * <p>The primary site name.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou Zone F</p>
         */
        public Builder primarySiteName(String primarySiteName) {
            this.primarySiteName = primarySiteName;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>700F1972-16A2-5639-A937-D2A6D61557B8</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The secondary site ID.</p>
         * 
         * <strong>example:</strong>
         * <p>si-0007rvzart0a2wpup82m</p>
         */
        public Builder secondarySiteId(String secondarySiteId) {
            this.secondarySiteId = secondarySiteId;
            return this;
        }

        /**
         * <p>The secondary site name.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou Zone D</p>
         */
        public Builder secondarySiteName(String secondarySiteName) {
            this.secondarySiteName = secondarySiteName;
            return this;
        }

        /**
         * <p>The site pair ID.</p>
         * 
         * <strong>example:</strong>
         * <p>s-000j6lhiuvdqakqa6k7l</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.sitePairId = sitePairId;
            return this;
        }

        /**
         * <p>The site pair type.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud2cloud</p>
         */
        public Builder sitePairType(String sitePairType) {
            this.sitePairType = sitePairType;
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
         * <p>The version number.</p>
         * 
         * <strong>example:</strong>
         * <p>3.7.3</p>
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public DescribeSitePairResponseBody build() {
            return new DescribeSitePairResponseBody(this);
        } 

    } 

}
