// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220926.models;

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
 * {@link UpdateKeywordLibRequest} extends {@link RequestModel}
 *
 * <p>UpdateKeywordLibRequest</p>
 */
public class UpdateKeywordLibRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DistanceEnabled")
    private Boolean distanceEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DistanceValue")
    private Integer distanceValue;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LibId")
    private String libId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LibName")
    private String libName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MatchMode")
    private String matchMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TenantCode")
    private String tenantCode;

    private UpdateKeywordLibRequest(Builder builder) {
        super(builder);
        this.distanceEnabled = builder.distanceEnabled;
        this.distanceValue = builder.distanceValue;
        this.libId = builder.libId;
        this.libName = builder.libName;
        this.matchMode = builder.matchMode;
        this.regionId = builder.regionId;
        this.tenantCode = builder.tenantCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateKeywordLibRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return distanceEnabled
     */
    public Boolean getDistanceEnabled() {
        return this.distanceEnabled;
    }

    /**
     * @return distanceValue
     */
    public Integer getDistanceValue() {
        return this.distanceValue;
    }

    /**
     * @return libId
     */
    public String getLibId() {
        return this.libId;
    }

    /**
     * @return libName
     */
    public String getLibName() {
        return this.libName;
    }

    /**
     * @return matchMode
     */
    public String getMatchMode() {
        return this.matchMode;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return tenantCode
     */
    public String getTenantCode() {
        return this.tenantCode;
    }

    public static final class Builder extends Request.Builder<UpdateKeywordLibRequest, Builder> {
        private Boolean distanceEnabled; 
        private Integer distanceValue; 
        private String libId; 
        private String libName; 
        private String matchMode; 
        private String regionId; 
        private String tenantCode; 

        private Builder() {
            super();
        } 

        private Builder(UpdateKeywordLibRequest request) {
            super(request);
            this.distanceEnabled = request.distanceEnabled;
            this.distanceValue = request.distanceValue;
            this.libId = request.libId;
            this.libName = request.libName;
            this.matchMode = request.matchMode;
            this.regionId = request.regionId;
            this.tenantCode = request.tenantCode;
        } 

        /**
         * <p>Specifies whether to enable the distance limit for combined words. If this parameter is not specified, the configuration is not modified.</p>
         */
        public Builder distanceEnabled(Boolean distanceEnabled) {
            this.putQueryParameter("DistanceEnabled", distanceEnabled);
            this.distanceEnabled = distanceEnabled;
            return this;
        }

        /**
         * <p>The distance between combined words, which is the maximum number of characters allowed between keywords in a combined word (&amp;). Valid values: 1 to 20000. This parameter takes effect only when DistanceEnabled is set to true. If this parameter is not specified, the configuration is not modified.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder distanceValue(Integer distanceValue) {
            this.putQueryParameter("DistanceValue", distanceValue);
            this.distanceValue = distanceValue;
            return this;
        }

        /**
         * <p>The ID of the keyword library.</p>
         * 
         * <strong>example:</strong>
         * <p>custom_6.2193748597</p>
         */
        public Builder libId(String libId) {
            this.putBodyParameter("LibId", libId);
            this.libId = libId;
            return this;
        }

        /**
         * <p>The name of the keyword library.</p>
         * 
         * <strong>example:</strong>
         * <p>Test library</p>
         */
        public Builder libName(String libName) {
            this.putBodyParameter("LibName", libName);
            this.libName = libName;
            return this;
        }

        /**
         * <p>The matching mode of the keyword library. A value of sentence indicates exact match, where a hit occurs only when the text is exactly the same as the keyword. A value of contain indicates inclusion match, where a hit occurs when the text contains the keyword. If this parameter is not specified, the configuration is not modified. The default value is contain.</p>
         * 
         * <strong>example:</strong>
         * <p>contain</p>
         */
        public Builder matchMode(String matchMode) {
            this.putQueryParameter("MatchMode", matchMode);
            this.matchMode = matchMode;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The tenant code.</p>
         * <ul>
         * <li>desensitize: desensitization library.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>desensitize</p>
         */
        public Builder tenantCode(String tenantCode) {
            this.putQueryParameter("TenantCode", tenantCode);
            this.tenantCode = tenantCode;
            return this;
        }

        @Override
        public UpdateKeywordLibRequest build() {
            return new UpdateKeywordLibRequest(this);
        } 

    } 

}
