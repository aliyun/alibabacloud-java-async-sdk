// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link UpdateCloudGtmAddressRequest} extends {@link RequestModel}
 *
 * <p>UpdateCloudGtmAddressRequest</p>
 */
public class UpdateCloudGtmAddressRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcceptLanguage")
    private String acceptLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Address")
    private String address;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddressId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String addressId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttributeInfo")
    private String attributeInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HealthJudgement")
    private String healthJudgement;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HealthTasks")
    private java.util.List<HealthTasks> healthTasks;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    private UpdateCloudGtmAddressRequest(Builder builder) {
        super(builder);
        this.acceptLanguage = builder.acceptLanguage;
        this.address = builder.address;
        this.addressId = builder.addressId;
        this.attributeInfo = builder.attributeInfo;
        this.clientToken = builder.clientToken;
        this.healthJudgement = builder.healthJudgement;
        this.healthTasks = builder.healthTasks;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCloudGtmAddressRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return acceptLanguage
     */
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    /**
     * @return address
     */
    public String getAddress() {
        return this.address;
    }

    /**
     * @return addressId
     */
    public String getAddressId() {
        return this.addressId;
    }

    /**
     * @return attributeInfo
     */
    public String getAttributeInfo() {
        return this.attributeInfo;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return healthJudgement
     */
    public String getHealthJudgement() {
        return this.healthJudgement;
    }

    /**
     * @return healthTasks
     */
    public java.util.List<HealthTasks> getHealthTasks() {
        return this.healthTasks;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder extends Request.Builder<UpdateCloudGtmAddressRequest, Builder> {
        private String acceptLanguage; 
        private String address; 
        private String addressId; 
        private String attributeInfo; 
        private String clientToken; 
        private String healthJudgement; 
        private java.util.List<HealthTasks> healthTasks; 
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCloudGtmAddressRequest request) {
            super(request);
            this.acceptLanguage = request.acceptLanguage;
            this.address = request.address;
            this.addressId = request.addressId;
            this.attributeInfo = request.attributeInfo;
            this.clientToken = request.clientToken;
            this.healthJudgement = request.healthJudgement;
            this.healthTasks = request.healthTasks;
            this.name = request.name;
        } 

        /**
         * <p>The language of the response. Valid values:</p>
         * <ul>
         * <li><p>zh-CN: Chinese</p>
         * </li>
         * <li><p>en-US (default): English</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>en-US</p>
         */
        public Builder acceptLanguage(String acceptLanguage) {
            this.putQueryParameter("AcceptLanguage", acceptLanguage);
            this.acceptLanguage = acceptLanguage;
            return this;
        }

        /**
         * <p>The updated IP address or domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>223.5.XX.XX</p>
         */
        public Builder address(String address) {
            this.putQueryParameter("Address", address);
            this.address = address;
            return this;
        }

        /**
         * <p>The unique ID of the address.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>addr-89518218114368****</p>
         */
        public Builder addressId(String addressId) {
            this.putQueryParameter("AddressId", addressId);
            this.addressId = addressId;
            return this;
        }

        /**
         * <p>The attribution information of the address.</p>
         * 
         * <strong>example:</strong>
         * <p>当前版本不支持此参数，不需要传入此参数。</p>
         */
        public Builder attributeInfo(String attributeInfo) {
            this.putQueryParameter("AttributeInfo", attributeInfo);
            this.attributeInfo = attributeInfo;
            return this;
        }

        /**
         * <p>A client token that is used to ensure the idempotence of the request. You can specify a custom value for this parameter, but you must make sure that the value is unique among different requests. The value can contain a maximum of 64 ASCII characters.</p>
         * 
         * <strong>example:</strong>
         * <p>1ae05db4-10e7-11ef-b126-00163e24****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The updated condition for determining the health status of the address:</p>
         * <ul>
         * <li><p>any_ok: At least one probe is normal for all health check templates.</p>
         * </li>
         * <li><p>p30_ok: At least 30% of the probes are normal for all health check templates.</p>
         * </li>
         * <li><p>p50_ok: At least 50% of the probes are normal for all health check templates.</p>
         * </li>
         * <li><p>p70_ok: At least 70% of the probes are normal for all health check templates.</p>
         * </li>
         * <li><p>all_ok: All probes are normal for all health check templates.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>p50_ok</p>
         */
        public Builder healthJudgement(String healthJudgement) {
            this.putQueryParameter("HealthJudgement", healthJudgement);
            this.healthJudgement = healthJudgement;
            return this;
        }

        /**
         * <p>The list of health check tasks.</p>
         */
        public Builder healthTasks(java.util.List<HealthTasks> healthTasks) {
            String healthTasksShrink = shrink(healthTasks, "HealthTasks", "json");
            this.putQueryParameter("HealthTasks", healthTasksShrink);
            this.healthTasks = healthTasks;
            return this;
        }

        /**
         * <p>The updated name of the address.</p>
         * 
         * <strong>example:</strong>
         * <p>Address-1</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        @Override
        public UpdateCloudGtmAddressRequest build() {
            return new UpdateCloudGtmAddressRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateCloudGtmAddressRequest} extends {@link TeaModel}
     *
     * <p>UpdateCloudGtmAddressRequest</p>
     */
    public static class HealthTasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        private HealthTasks(Builder builder) {
            this.port = builder.port;
            this.templateId = builder.templateId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HealthTasks create() {
            return builder().build();
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        public static final class Builder {
            private Integer port; 
            private String templateId; 

            private Builder() {
            } 

            private Builder(HealthTasks model) {
                this.port = model.port;
                this.templateId = model.templateId;
            } 

            /**
             * <p>The service port of the target address for the health check. You cannot configure a service port if the health check uses the ping protocol.</p>
             * <ul>
             * <li><p>If you leave this parameter empty, the currently configured port is deleted.</p>
             * </li>
             * <li><p>If you specify a value for this parameter, the port is updated to the specified value.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The ID of the health check template associated with the address. This parameter is required if you configure a health check port.</p>
             * <ul>
             * <li><p>If you leave this parameter empty, the currently configured health check template is deleted.</p>
             * </li>
             * <li><p>If you specify a value for this parameter, the health check template is updated to the specified value.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>mtp-89518052425100****</p>
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            public HealthTasks build() {
                return new HealthTasks(this);
            } 

        } 

    }
}
