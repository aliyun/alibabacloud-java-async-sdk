// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link DownloadControlHintConfig} extends {@link TeaModel}
 *
 * <p>DownloadControlHintConfig</p>
 */
public class DownloadControlHintConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BlockTextEn")
    private DownloadControlHintText blockTextEn;

    @com.aliyun.core.annotation.NameInMap("BlockTextZh")
    private DownloadControlHintText blockTextZh;

    private DownloadControlHintConfig(Builder builder) {
        this.blockTextEn = builder.blockTextEn;
        this.blockTextZh = builder.blockTextZh;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DownloadControlHintConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return blockTextEn
     */
    public DownloadControlHintText getBlockTextEn() {
        return this.blockTextEn;
    }

    /**
     * @return blockTextZh
     */
    public DownloadControlHintText getBlockTextZh() {
        return this.blockTextZh;
    }

    public static final class Builder {
        private DownloadControlHintText blockTextEn; 
        private DownloadControlHintText blockTextZh; 

        private Builder() {
        } 

        private Builder(DownloadControlHintConfig model) {
            this.blockTextEn = model.blockTextEn;
            this.blockTextZh = model.blockTextZh;
        } 

        /**
         * BlockTextEn.
         */
        public Builder blockTextEn(DownloadControlHintText blockTextEn) {
            this.blockTextEn = blockTextEn;
            return this;
        }

        /**
         * BlockTextZh.
         */
        public Builder blockTextZh(DownloadControlHintText blockTextZh) {
            this.blockTextZh = blockTextZh;
            return this;
        }

        public DownloadControlHintConfig build() {
            return new DownloadControlHintConfig(this);
        } 

    } 

}
