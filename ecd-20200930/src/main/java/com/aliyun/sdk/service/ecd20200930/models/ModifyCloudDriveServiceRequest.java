// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link ModifyCloudDriveServiceRequest} extends {@link RequestModel}
 *
 * <p>ModifyCloudDriveServiceRequest</p>
 */
public class ModifyCloudDriveServiceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllowClientDisplay")
    private String allowClientDisplay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoCreateUserEnable")
    private String autoCreateUserEnable;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoCreateUserMaxSize")
    private Long autoCreateUserMaxSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CdsId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cdsId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CdsName")
    private String cdsName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxSize")
    @com.aliyun.core.annotation.Validation()
    private Long maxSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private ModifyCloudDriveServiceRequest(Builder builder) {
        super(builder);
        this.allowClientDisplay = builder.allowClientDisplay;
        this.autoCreateUserEnable = builder.autoCreateUserEnable;
        this.autoCreateUserMaxSize = builder.autoCreateUserMaxSize;
        this.cdsId = builder.cdsId;
        this.cdsName = builder.cdsName;
        this.maxSize = builder.maxSize;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyCloudDriveServiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allowClientDisplay
     */
    public String getAllowClientDisplay() {
        return this.allowClientDisplay;
    }

    /**
     * @return autoCreateUserEnable
     */
    public String getAutoCreateUserEnable() {
        return this.autoCreateUserEnable;
    }

    /**
     * @return autoCreateUserMaxSize
     */
    public Long getAutoCreateUserMaxSize() {
        return this.autoCreateUserMaxSize;
    }

    /**
     * @return cdsId
     */
    public String getCdsId() {
        return this.cdsId;
    }

    /**
     * @return cdsName
     */
    public String getCdsName() {
        return this.cdsName;
    }

    /**
     * @return maxSize
     */
    public Long getMaxSize() {
        return this.maxSize;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<ModifyCloudDriveServiceRequest, Builder> {
        private String allowClientDisplay; 
        private String autoCreateUserEnable; 
        private Long autoCreateUserMaxSize; 
        private String cdsId; 
        private String cdsName; 
        private Long maxSize; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyCloudDriveServiceRequest request) {
            super(request);
            this.allowClientDisplay = request.allowClientDisplay;
            this.autoCreateUserEnable = request.autoCreateUserEnable;
            this.autoCreateUserMaxSize = request.autoCreateUserMaxSize;
            this.cdsId = request.cdsId;
            this.cdsName = request.cdsName;
            this.maxSize = request.maxSize;
            this.regionId = request.regionId;
        } 

        /**
         * <p>Specifies whether to allow users to log on to the cloud disk by using a software client.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        public Builder allowClientDisplay(String allowClientDisplay) {
            this.putQueryParameter("AllowClientDisplay", allowClientDisplay);
            this.allowClientDisplay = allowClientDisplay;
            return this;
        }

        /**
         * <p>Specifies whether to automatically create a personal space for a cloud disk user after the user is successfully added in user management.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        public Builder autoCreateUserEnable(String autoCreateUserEnable) {
            this.putQueryParameter("AutoCreateUserEnable", autoCreateUserEnable);
            this.autoCreateUserEnable = autoCreateUserEnable;
            return this;
        }

        /**
         * <p>The maximum personal space capacity for a user during the automatic creation of a cloud disk user, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>536870912</p>
         */
        public Builder autoCreateUserMaxSize(Long autoCreateUserMaxSize) {
            this.putQueryParameter("AutoCreateUserMaxSize", autoCreateUserMaxSize);
            this.autoCreateUserMaxSize = autoCreateUserMaxSize;
            return this;
        }

        /**
         * <p>The ID of the Wuying cloud disk.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+cds-346063****</p>
         */
        public Builder cdsId(String cdsId) {
            this.putQueryParameter("CdsId", cdsId);
            this.cdsId = cdsId;
            return this;
        }

        /**
         * <p>The name of the Wuying cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>Wuying cloud disk</p>
         */
        public Builder cdsName(String cdsName) {
            this.putQueryParameter("CdsName", cdsName);
            this.cdsName = cdsName;
            return this;
        }

        /**
         * <p>The maximum storage capacity of the cloud disk, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>536870912000</p>
         */
        public Builder maxSize(Long maxSize) {
            this.putQueryParameter("MaxSize", maxSize);
            this.maxSize = maxSize;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public ModifyCloudDriveServiceRequest build() {
            return new ModifyCloudDriveServiceRequest(this);
        } 

    } 

}
