// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.clickhouse20230522.models;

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
 * {@link CreateLangfuseInstanceRequest} extends {@link RequestModel}
 *
 * <p>CreateLangfuseInstanceRequest</p>
 */
public class CreateLangfuseInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClickHouseInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clickHouseInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClickHouseInstanceType")
    private String clickHouseInstanceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MultiZone")
    private java.util.List<MultiZone> multiZone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private CreateLangfuseInstanceRequest(Builder builder) {
        super(builder);
        this.clickHouseInstanceId = builder.clickHouseInstanceId;
        this.clickHouseInstanceType = builder.clickHouseInstanceType;
        this.clientToken = builder.clientToken;
        this.multiZone = builder.multiZone;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLangfuseInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clickHouseInstanceId
     */
    public String getClickHouseInstanceId() {
        return this.clickHouseInstanceId;
    }

    /**
     * @return clickHouseInstanceType
     */
    public String getClickHouseInstanceType() {
        return this.clickHouseInstanceType;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return multiZone
     */
    public java.util.List<MultiZone> getMultiZone() {
        return this.multiZone;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<CreateLangfuseInstanceRequest, Builder> {
        private String clickHouseInstanceId; 
        private String clickHouseInstanceType; 
        private String clientToken; 
        private java.util.List<MultiZone> multiZone; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(CreateLangfuseInstanceRequest request) {
            super(request);
            this.clickHouseInstanceId = request.clickHouseInstanceId;
            this.clickHouseInstanceType = request.clickHouseInstanceType;
            this.clientToken = request.clientToken;
            this.multiZone = request.multiZone;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The ID of the ApsaraDB for ClickHouse instance. Both ApsaraDB for ClickHouse Community Edition and Enterprise Edition are supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cc-****</p>
         */
        public Builder clickHouseInstanceId(String clickHouseInstanceId) {
            this.putQueryParameter("ClickHouseInstanceId", clickHouseInstanceId);
            this.clickHouseInstanceId = clickHouseInstanceId;
            return this;
        }

        /**
         * <p>The type of the ApsaraDB for ClickHouse instance. Both ApsaraDB for ClickHouse Community Edition and Enterprise Edition are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder clickHouseInstanceType(String clickHouseInstanceType) {
            this.putQueryParameter("ClickHouseInstanceType", clickHouseInstanceType);
            this.clickHouseInstanceType = clickHouseInstanceType;
            return this;
        }

        /**
         * <p>The idempotence parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>E3872AD5-EC4A-45F8-B445-F*******</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>可选。显式传入时使用完整列表，未传时继承源ClickHouse实例拓扑。支持1至3个不同可用区，每区恰好一个交换机。所有交换机必须属于源ClickHouse实例的VPC及指定可用区，允许与源实例跨可用区。</p>
         */
        public Builder multiZone(java.util.List<MultiZone> multiZone) {
            String multiZoneShrink = shrink(multiZone, "MultiZone", "json");
            this.putQueryParameter("MultiZone", multiZoneShrink);
            this.multiZone = multiZone;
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
        public CreateLangfuseInstanceRequest build() {
            return new CreateLangfuseInstanceRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateLangfuseInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreateLangfuseInstanceRequest</p>
     */
    public static class MultiZone extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("VSwitchIds")
        private java.util.List<String> vSwitchIds;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private MultiZone(Builder builder) {
            this.vSwitchIds = builder.vSwitchIds;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MultiZone create() {
            return builder().build();
        }

        /**
         * @return vSwitchIds
         */
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private java.util.List<String> vSwitchIds; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(MultiZone model) {
                this.vSwitchIds = model.vSwitchIds;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>该可用区的交换机ID列表，仅支持一个交换机；交换机必须属于源ClickHouse实例的VPC及指定可用区。</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;vsw-bp17twg9b01cjz4nw2uyh&quot;]</p>
             */
            public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
                this.vSwitchIds = vSwitchIds;
                return this;
            }

            /**
             * ZoneId.
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public MultiZone build() {
                return new MultiZone(this);
            } 

        } 

    }
}
