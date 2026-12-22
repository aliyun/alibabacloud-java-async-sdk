// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link PrivatePoolOptions} extends {@link TeaModel}
 *
 * <p>PrivatePoolOptions</p>
 */
public class PrivatePoolOptions extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MatchCriteria")
    private String matchCriteria;

    @com.aliyun.core.annotation.NameInMap("PrivatePoolIds")
    private java.util.List<String> privatePoolIds;

    private PrivatePoolOptions(Builder builder) {
        this.matchCriteria = builder.matchCriteria;
        this.privatePoolIds = builder.privatePoolIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PrivatePoolOptions create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return matchCriteria
     */
    public String getMatchCriteria() {
        return this.matchCriteria;
    }

    /**
     * @return privatePoolIds
     */
    public java.util.List<String> getPrivatePoolIds() {
        return this.privatePoolIds;
    }

    public static final class Builder {
        private String matchCriteria; 
        private java.util.List<String> privatePoolIds; 

        private Builder() {
        } 

        private Builder(PrivatePoolOptions model) {
            this.matchCriteria = model.matchCriteria;
            this.privatePoolIds = model.privatePoolIds;
        } 

        /**
         * <p>The private pool capacity options for instance startup. After an elasticity assurance or capacity reservation takes effect, private pool capacity is generated for you to select when starting instances. Valid values:</p>
         * <ul>
         * <li>Open: open mode. The system automatically matches open private pool capacity. If no eligible private pool capacity is available, public pool resources are used. In this mode, you do not need to specify the PrivatePoolIds parameter.</li>
         * <li>Target: targeted mode. The instance is started by using the specified private pool capacity. If the specified private pool capacity is unavailable, the instance fails to start. In this mode, you must specify a private pool ID, which means the PrivatePoolIds parameter is required.</li>
         * <li>None: no private pool mode. The instance is started without using private pool capacity.
         * Default value: None.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Open</p>
         */
        public Builder matchCriteria(String matchCriteria) {
            this.matchCriteria = matchCriteria;
            return this;
        }

        /**
         * <p>The list of private pool IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;eap-bp67acfmxazb4****&quot;]</p>
         */
        public Builder privatePoolIds(java.util.List<String> privatePoolIds) {
            this.privatePoolIds = privatePoolIds;
            return this;
        }

        public PrivatePoolOptions build() {
            return new PrivatePoolOptions(this);
        } 

    } 

}
