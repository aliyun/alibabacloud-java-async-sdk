// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeSaeMsgByPodListRequest} extends {@link RequestModel}
 *
 * <p>DescribeSaeMsgByPodListRequest</p>
 */
public class DescribeSaeMsgByPodListRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PodIdList")
    private java.util.List<String> podIdList;

    private DescribeSaeMsgByPodListRequest(Builder builder) {
        super(builder);
        this.lang = builder.lang;
        this.podIdList = builder.podIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSaeMsgByPodListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return podIdList
     */
    public java.util.List<String> getPodIdList() {
        return this.podIdList;
    }

    public static final class Builder extends Request.Builder<DescribeSaeMsgByPodListRequest, Builder> {
        private String lang; 
        private java.util.List<String> podIdList; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSaeMsgByPodListRequest request) {
            super(request);
            this.lang = request.lang;
            this.podIdList = request.podIdList;
        } 

        /**
         * <p>The message language. Valid values:</p>
         * <ul>
         * <li>zh: Chinese.</li>
         * <li>en: English.</li>
         * </ul>
         * <p>Default value: zh.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The list of pod UIDs of the SAE instances to query. You can specify up to 50 pod UIDs.</p>
         */
        public Builder podIdList(java.util.List<String> podIdList) {
            this.putQueryParameter("PodIdList", podIdList);
            this.podIdList = podIdList;
            return this;
        }

        @Override
        public DescribeSaeMsgByPodListRequest build() {
            return new DescribeSaeMsgByPodListRequest(this);
        } 

    } 

}
