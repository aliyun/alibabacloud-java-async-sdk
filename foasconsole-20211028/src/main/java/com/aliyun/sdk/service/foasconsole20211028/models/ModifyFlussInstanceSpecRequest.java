// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.foasconsole20211028.models;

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
 * {@link ModifyFlussInstanceSpecRequest} extends {@link RequestModel}
 *
 * <p>ModifyFlussInstanceSpecRequest</p>
 */
public class ModifyFlussInstanceSpecRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FlussResourceSpec")
    @com.aliyun.core.annotation.Validation(required = true)
    private FlussResourceSpec flussResourceSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PromotionCode")
    private String promotionCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Region")
    @com.aliyun.core.annotation.Validation(required = true)
    private String region;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UsePromotionCode")
    private Boolean usePromotionCode;

    private ModifyFlussInstanceSpecRequest(Builder builder) {
        super(builder);
        this.flussResourceSpec = builder.flussResourceSpec;
        this.instanceId = builder.instanceId;
        this.promotionCode = builder.promotionCode;
        this.region = builder.region;
        this.usePromotionCode = builder.usePromotionCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyFlussInstanceSpecRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return flussResourceSpec
     */
    public FlussResourceSpec getFlussResourceSpec() {
        return this.flussResourceSpec;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return promotionCode
     */
    public String getPromotionCode() {
        return this.promotionCode;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return usePromotionCode
     */
    public Boolean getUsePromotionCode() {
        return this.usePromotionCode;
    }

    public static final class Builder extends Request.Builder<ModifyFlussInstanceSpecRequest, Builder> {
        private FlussResourceSpec flussResourceSpec; 
        private String instanceId; 
        private String promotionCode; 
        private String region; 
        private Boolean usePromotionCode; 

        private Builder() {
            super();
        } 

        private Builder(ModifyFlussInstanceSpecRequest request) {
            super(request);
            this.flussResourceSpec = request.flussResourceSpec;
            this.instanceId = request.instanceId;
            this.promotionCode = request.promotionCode;
            this.region = request.region;
            this.usePromotionCode = request.usePromotionCode;
        } 

        /**
         * <p>The target resource specifications after the modification. Specify the value based on the <code>FlussResourceSpec</code> structure. For example, you can specify the node specifications for TabletServer in the target specifications.</p>
         * <p>This parameter is required.</p>
         */
        public Builder flussResourceSpec(FlussResourceSpec flussResourceSpec) {
            String flussResourceSpecShrink = shrink(flussResourceSpec, "FlussResourceSpec", "json");
            this.putBodyParameter("FlussResourceSpec", flussResourceSpecShrink);
            this.flussResourceSpec = flussResourceSpec;
            return this;
        }

        /**
         * <p>The ID of the Apache Fluss instance whose resource specifications you want to modify.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>fluss-cn-gyj4k2tbg01</p>
         */
        public Builder instanceId(String instanceId) {
            this.putBodyParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The coupon code used for this specification change.</p>
         * 
         * <strong>example:</strong>
         * <p>500011220010099</p>
         */
        public Builder promotionCode(String promotionCode) {
            this.putBodyParameter("PromotionCode", promotionCode);
            this.promotionCode = promotionCode;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder region(String region) {
            this.putBodyParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>Specifies whether to use a coupon for this specification change.</p>
         */
        public Builder usePromotionCode(Boolean usePromotionCode) {
            this.putBodyParameter("UsePromotionCode", usePromotionCode);
            this.usePromotionCode = usePromotionCode;
            return this;
        }

        @Override
        public ModifyFlussInstanceSpecRequest build() {
            return new ModifyFlussInstanceSpecRequest(this);
        } 

    } 

}
