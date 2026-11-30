// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link ExpertResourceSetting} extends {@link TeaModel}
 *
 * <p>ExpertResourceSetting</p>
 */
public class ExpertResourceSetting extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("jobmanagerResourceSettingSpec")
    private BasicResourceSettingSpec jobmanagerResourceSettingSpec;

    @com.aliyun.core.annotation.NameInMap("resourcePlan")
    private String resourcePlan;

    private ExpertResourceSetting(Builder builder) {
        this.jobmanagerResourceSettingSpec = builder.jobmanagerResourceSettingSpec;
        this.resourcePlan = builder.resourcePlan;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExpertResourceSetting create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobmanagerResourceSettingSpec
     */
    public BasicResourceSettingSpec getJobmanagerResourceSettingSpec() {
        return this.jobmanagerResourceSettingSpec;
    }

    /**
     * @return resourcePlan
     */
    public String getResourcePlan() {
        return this.resourcePlan;
    }

    public static final class Builder {
        private BasicResourceSettingSpec jobmanagerResourceSettingSpec; 
        private String resourcePlan; 

        private Builder() {
        } 

        private Builder(ExpertResourceSetting model) {
            this.jobmanagerResourceSettingSpec = model.jobmanagerResourceSettingSpec;
            this.resourcePlan = model.resourcePlan;
        } 

        /**
         * <p>The basic resource settings for JobManager.</p>
         */
        public Builder jobmanagerResourceSettingSpec(BasicResourceSettingSpec jobmanagerResourceSettingSpec) {
            this.jobmanagerResourceSettingSpec = jobmanagerResourceSettingSpec;
            return this;
        }

        /**
         * <p>The resource configuration plan for expert mode.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ssgProfiles&quot;:[{&quot;name&quot;:&quot;default&quot;,&quot;cpu&quot;:1.13,&quot;heap&quot;:&quot;1 gb&quot;,&quot;offHeap&quot;:&quot;32 mb&quot;,&quot;managed&quot;:{},&quot;extended&quot;:{}}],&quot;nodes&quot;:[{&quot;id&quot;:1,&quot;type&quot;:&quot;StreamExecTableSourceScan&quot;,&quot;desc&quot;:&quot;Source: datagen_source[78]&quot;,&quot;profile&quot;:{&quot;group&quot;:&quot;default&quot;,&quot;parallelism&quot;:1,&quot;maxParallelism&quot;:32768,&quot;minParallelism&quot;:1}},{&quot;id&quot;:2,&quot;type&quot;:&quot;StreamExecSink&quot;,&quot;desc&quot;:&quot;Sink: blackhole_sink[79]&quot;,&quot;profile&quot;:{&quot;group&quot;:&quot;default&quot;,&quot;parallelism&quot;:1,&quot;maxParallelism&quot;:32768,&quot;minParallelism&quot;:1}}],&quot;edges&quot;:[{&quot;source&quot;:1,&quot;target&quot;:2,&quot;mode&quot;:&quot;PIPELINED&quot;,&quot;strategy&quot;:&quot;FORWARD&quot;}],&quot;vertices&quot;:{&quot;717c7b8afebbfb7137f6f0f99beb2a94&quot;:[1,2]}}</p>
         */
        public Builder resourcePlan(String resourcePlan) {
            this.resourcePlan = resourcePlan;
            return this;
        }

        public ExpertResourceSetting build() {
            return new ExpertResourceSetting(this);
        } 

    } 

}
