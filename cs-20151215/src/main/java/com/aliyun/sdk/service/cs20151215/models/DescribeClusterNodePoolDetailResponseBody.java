// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cs20151215.models;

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
 * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeClusterNodePoolDetailResponseBody</p>
 */
public class DescribeClusterNodePoolDetailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("auto_mode")
    private AutoMode autoMode;

    @com.aliyun.core.annotation.NameInMap("auto_scaling")
    private AutoScaling autoScaling;

    @com.aliyun.core.annotation.NameInMap("eflo_node_group")
    private EfloNodeGroup efloNodeGroup;

    @com.aliyun.core.annotation.NameInMap("host_network")
    private Boolean hostNetwork;

    @com.aliyun.core.annotation.NameInMap("interconnect_config")
    private InterconnectConfig interconnectConfig;

    @com.aliyun.core.annotation.NameInMap("interconnect_mode")
    private String interconnectMode;

    @com.aliyun.core.annotation.NameInMap("intranet")
    private Boolean intranet;

    @com.aliyun.core.annotation.NameInMap("kubernetes_config")
    private KubernetesConfig kubernetesConfig;

    @com.aliyun.core.annotation.NameInMap("management")
    private Management management;

    @com.aliyun.core.annotation.NameInMap("max_nodes")
    private Long maxNodes;

    @com.aliyun.core.annotation.NameInMap("node_components")
    private java.util.List<NodeComponents> nodeComponents;

    @com.aliyun.core.annotation.NameInMap("node_config")
    private NodeConfig nodeConfig;

    @com.aliyun.core.annotation.NameInMap("nodepool_info")
    private NodepoolInfo nodepoolInfo;

    @com.aliyun.core.annotation.NameInMap("scaling_group")
    private ScalingGroup scalingGroup;

    @com.aliyun.core.annotation.NameInMap("status")
    private Status status;

    @com.aliyun.core.annotation.NameInMap("tee_config")
    private TeeConfig teeConfig;

    private DescribeClusterNodePoolDetailResponseBody(Builder builder) {
        this.autoMode = builder.autoMode;
        this.autoScaling = builder.autoScaling;
        this.efloNodeGroup = builder.efloNodeGroup;
        this.hostNetwork = builder.hostNetwork;
        this.interconnectConfig = builder.interconnectConfig;
        this.interconnectMode = builder.interconnectMode;
        this.intranet = builder.intranet;
        this.kubernetesConfig = builder.kubernetesConfig;
        this.management = builder.management;
        this.maxNodes = builder.maxNodes;
        this.nodeComponents = builder.nodeComponents;
        this.nodeConfig = builder.nodeConfig;
        this.nodepoolInfo = builder.nodepoolInfo;
        this.scalingGroup = builder.scalingGroup;
        this.status = builder.status;
        this.teeConfig = builder.teeConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeClusterNodePoolDetailResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoMode
     */
    public AutoMode getAutoMode() {
        return this.autoMode;
    }

    /**
     * @return autoScaling
     */
    public AutoScaling getAutoScaling() {
        return this.autoScaling;
    }

    /**
     * @return efloNodeGroup
     */
    public EfloNodeGroup getEfloNodeGroup() {
        return this.efloNodeGroup;
    }

    /**
     * @return hostNetwork
     */
    public Boolean getHostNetwork() {
        return this.hostNetwork;
    }

    /**
     * @return interconnectConfig
     */
    public InterconnectConfig getInterconnectConfig() {
        return this.interconnectConfig;
    }

    /**
     * @return interconnectMode
     */
    public String getInterconnectMode() {
        return this.interconnectMode;
    }

    /**
     * @return intranet
     */
    public Boolean getIntranet() {
        return this.intranet;
    }

    /**
     * @return kubernetesConfig
     */
    public KubernetesConfig getKubernetesConfig() {
        return this.kubernetesConfig;
    }

    /**
     * @return management
     */
    public Management getManagement() {
        return this.management;
    }

    /**
     * @return maxNodes
     */
    public Long getMaxNodes() {
        return this.maxNodes;
    }

    /**
     * @return nodeComponents
     */
    public java.util.List<NodeComponents> getNodeComponents() {
        return this.nodeComponents;
    }

    /**
     * @return nodeConfig
     */
    public NodeConfig getNodeConfig() {
        return this.nodeConfig;
    }

    /**
     * @return nodepoolInfo
     */
    public NodepoolInfo getNodepoolInfo() {
        return this.nodepoolInfo;
    }

    /**
     * @return scalingGroup
     */
    public ScalingGroup getScalingGroup() {
        return this.scalingGroup;
    }

    /**
     * @return status
     */
    public Status getStatus() {
        return this.status;
    }

    /**
     * @return teeConfig
     */
    public TeeConfig getTeeConfig() {
        return this.teeConfig;
    }

    public static final class Builder {
        private AutoMode autoMode; 
        private AutoScaling autoScaling; 
        private EfloNodeGroup efloNodeGroup; 
        private Boolean hostNetwork; 
        private InterconnectConfig interconnectConfig; 
        private String interconnectMode; 
        private Boolean intranet; 
        private KubernetesConfig kubernetesConfig; 
        private Management management; 
        private Long maxNodes; 
        private java.util.List<NodeComponents> nodeComponents; 
        private NodeConfig nodeConfig; 
        private NodepoolInfo nodepoolInfo; 
        private ScalingGroup scalingGroup; 
        private Status status; 
        private TeeConfig teeConfig; 

        private Builder() {
        } 

        private Builder(DescribeClusterNodePoolDetailResponseBody model) {
            this.autoMode = model.autoMode;
            this.autoScaling = model.autoScaling;
            this.efloNodeGroup = model.efloNodeGroup;
            this.hostNetwork = model.hostNetwork;
            this.interconnectConfig = model.interconnectConfig;
            this.interconnectMode = model.interconnectMode;
            this.intranet = model.intranet;
            this.kubernetesConfig = model.kubernetesConfig;
            this.management = model.management;
            this.maxNodes = model.maxNodes;
            this.nodeComponents = model.nodeComponents;
            this.nodeConfig = model.nodeConfig;
            this.nodepoolInfo = model.nodepoolInfo;
            this.scalingGroup = model.scalingGroup;
            this.status = model.status;
            this.teeConfig = model.teeConfig;
        } 

        /**
         * <p>インテリジェント管理構成。</p>
         */
        public Builder autoMode(AutoMode autoMode) {
            this.autoMode = autoMode;
            return this;
        }

        /**
         * <p>ノードプールの auto scaling 構成。</p>
         */
        public Builder autoScaling(AutoScaling autoScaling) {
            this.autoScaling = autoScaling;
            return this;
        }

        /**
         * <p>Lingjun ノードグループ情報 (フォーマット)。</p>
         */
        public Builder efloNodeGroup(EfloNodeGroup efloNodeGroup) {
            this.efloNodeGroup = efloNodeGroup;
            return this;
        }

        /**
         * <p>Pod ネットワークモードでホストネットワークモードを使用するかどうかを指定します。</p>
         * <ul>
         * <li>true: ホストネットワーク。Pod はホストのネットワークスタックを直接使用し、ホストと IP アドレスおよびポートを共有します。</li>
         * <li>false: コンテナネットワーク。Pod は独立したネットワークスタックを持ち、ホストのネットワークポートを占有しません。</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hostNetwork(Boolean hostNetwork) {
            this.hostNetwork = hostNetwork;
            return this;
        }

        /**
         * <p><strong>[非推奨]</strong></p>
         * <p>エッジノードプールのネットワーク関連の構成。この値は、タイプが edge のノードプールに対してのみ意味を持ちます。</p>
         */
        public Builder interconnectConfig(InterconnectConfig interconnectConfig) {
            this.interconnectConfig = interconnectConfig;
            return this;
        }

        /**
         * <p>エッジノードプールのネットワークタイプ。このパラメーターは、タイプが edge のノードプールに対してのみ有効です。有効な値:</p>
         * <ul>
         * <li>basic: パブリックネットワーク。クラウドノードプール内のノードは、パブリックネットワーク経由でクラウドノードと対話します。クラウドノードプール内のアプリケーションは、クラウド VPC の内部ネットワークに直接アクセスできません。</li>
         * <li>private: 非公開ネットワーク。クラウドノードプール内のノードは、Express Connect 回線、VPN、または CEN を介してクラウドとオンプレミスネットワークを接続します。これにより、クラウドエッジ間の通信品質が向上し、より効果的なセキュリティ保証が提供されます。</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>basic</p>
         */
        public Builder interconnectMode(String interconnectMode) {
            this.interconnectMode = interconnectMode;
            return this;
        }

        /**
         * <p>エッジノードプール内のノードがレイヤー 3 ネットワーク経由で相互に通信する作業ができるかどうかを示します。</p>
         * <ul>
         * <li>true: 接続済み。ノードプール内のすべてのノードがレイヤー 3 ネットワーク経由で相互に通信できます。</li>
         * <li>false: 切断済み。ノードプール内のすべてのノードはレイヤー 3 ネットワーク経由で相互に通信できません。</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder intranet(Boolean intranet) {
            this.intranet = intranet;
            return this;
        }

        /**
         * <p>クラスター関連の構成。</p>
         */
        public Builder kubernetesConfig(KubernetesConfig kubernetesConfig) {
            this.kubernetesConfig = kubernetesConfig;
            return this;
        }

        /**
         * <p>マネージドノードプールの構成。</p>
         */
        public Builder management(Management management) {
            this.management = management;
            return this;
        }

        /**
         * <p><strong>[非推奨]</strong></p>
         * <p>エッジノードプールで許可されるノードの最大値。</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxNodes(Long maxNodes) {
            this.maxNodes = maxNodes;
            return this;
        }

        /**
         * <p>ノードコンポーネントのリスト。</p>
         */
        public Builder nodeComponents(java.util.List<NodeComponents> nodeComponents) {
            this.nodeComponents = nodeComponents;
            return this;
        }

        /**
         * <p>ノード構成。</p>
         */
        public Builder nodeConfig(NodeConfig nodeConfig) {
            this.nodeConfig = nodeConfig;
            return this;
        }

        /**
         * <p>ノードプールの構成。</p>
         */
        public Builder nodepoolInfo(NodepoolInfo nodepoolInfo) {
            this.nodepoolInfo = nodepoolInfo;
            return this;
        }

        /**
         * <p>ノードプールのスケーリンググループ構成。</p>
         */
        public Builder scalingGroup(ScalingGroup scalingGroup) {
            this.scalingGroup = scalingGroup;
            return this;
        }

        /**
         * <p>ノードプールのステータス。</p>
         */
        public Builder status(Status status) {
            this.status = status;
            return this;
        }

        /**
         * <p>機密コンピューティングクラスターの構成。</p>
         */
        public Builder teeConfig(TeeConfig teeConfig) {
            this.teeConfig = teeConfig;
            return this;
        }

        public DescribeClusterNodePoolDetailResponseBody build() {
            return new DescribeClusterNodePoolDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class AutoMode extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enable")
        private Boolean enable;

        private AutoMode(Builder builder) {
            this.enable = builder.enable;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoMode create() {
            return builder().build();
        }

        /**
         * @return enable
         */
        public Boolean getEnable() {
            return this.enable;
        }

        public static final class Builder {
            private Boolean enable; 

            private Builder() {
            } 

            private Builder(AutoMode model) {
                this.enable = model.enable;
            } 

            /**
             * <p>インテリジェント管理が有効かどうかを示します。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            public AutoMode build() {
                return new AutoMode(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class ScalingConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("gpu_utilization_threshold")
        private String gpuUtilizationThreshold;

        @com.aliyun.core.annotation.NameInMap("scale_down_enabled")
        private Boolean scaleDownEnabled;

        @com.aliyun.core.annotation.NameInMap("unneeded_duration")
        private String unneededDuration;

        @com.aliyun.core.annotation.NameInMap("utilization_threshold")
        private String utilizationThreshold;

        private ScalingConfig(Builder builder) {
            this.gpuUtilizationThreshold = builder.gpuUtilizationThreshold;
            this.scaleDownEnabled = builder.scaleDownEnabled;
            this.unneededDuration = builder.unneededDuration;
            this.utilizationThreshold = builder.utilizationThreshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScalingConfig create() {
            return builder().build();
        }

        /**
         * @return gpuUtilizationThreshold
         */
        public String getGpuUtilizationThreshold() {
            return this.gpuUtilizationThreshold;
        }

        /**
         * @return scaleDownEnabled
         */
        public Boolean getScaleDownEnabled() {
            return this.scaleDownEnabled;
        }

        /**
         * @return unneededDuration
         */
        public String getUnneededDuration() {
            return this.unneededDuration;
        }

        /**
         * @return utilizationThreshold
         */
        public String getUtilizationThreshold() {
            return this.utilizationThreshold;
        }

        public static final class Builder {
            private String gpuUtilizationThreshold; 
            private Boolean scaleDownEnabled; 
            private String unneededDuration; 
            private String utilizationThreshold; 

            private Builder() {
            } 

            private Builder(ScalingConfig model) {
                this.gpuUtilizationThreshold = model.gpuUtilizationThreshold;
                this.scaleDownEnabled = model.scaleDownEnabled;
                this.unneededDuration = model.unneededDuration;
                this.utilizationThreshold = model.utilizationThreshold;
            } 

            /**
             * <p>GPU ノードの低使用率しきい値。有効な値: [0,1]。指定されていない場合、グローバルの --scale-down-gpu-utilization-threshold 値が継承されます。</p>
             * 
             * <strong>example:</strong>
             * <p>0.3</p>
             */
            public Builder gpuUtilizationThreshold(String gpuUtilizationThreshold) {
                this.gpuUtilizationThreshold = gpuUtilizationThreshold;
                return this;
            }

            /**
             * <p>このノードプールのスケールダウンを有効にするかどうかを指定します。指定されていない場合、グローバルの --scale-down-enabled 値が継承されます。</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder scaleDownEnabled(Boolean scaleDownEnabled) {
                this.scaleDownEnabled = scaleDownEnabled;
                return this;
            }

            /**
             * <p>ノードがスケールダウンされるまでに継続的に低使用率である持続時間。10m や 1h などの Go の duration 構文を使用します。指定されていない場合、グローバルの --scale-down-unneeded-time 値が継承されます。</p>
             * 
             * <strong>example:</strong>
             * <p>10m</p>
             */
            public Builder unneededDuration(String unneededDuration) {
                this.unneededDuration = unneededDuration;
                return this;
            }

            /**
             * <p>標準ノードの低使用率しきい値。有効な値: [0,1]。指定されていない場合、グローバルの --scale-down-utilization-threshold 値が継承されます。</p>
             * 
             * <strong>example:</strong>
             * <p>0.5</p>
             */
            public Builder utilizationThreshold(String utilizationThreshold) {
                this.utilizationThreshold = utilizationThreshold;
                return this;
            }

            public ScalingConfig build() {
                return new ScalingConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class AutoScaling extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("eip_bandwidth")
        private Long eipBandwidth;

        @com.aliyun.core.annotation.NameInMap("eip_internet_charge_type")
        private String eipInternetChargeType;

        @com.aliyun.core.annotation.NameInMap("enable")
        private Boolean enable;

        @com.aliyun.core.annotation.NameInMap("is_bond_eip")
        private Boolean isBondEip;

        @com.aliyun.core.annotation.NameInMap("max_instances")
        private Long maxInstances;

        @com.aliyun.core.annotation.NameInMap("min_instances")
        private Long minInstances;

        @com.aliyun.core.annotation.NameInMap("priority_policy")
        private String priorityPolicy;

        @com.aliyun.core.annotation.NameInMap("scaling_config")
        private ScalingConfig scalingConfig;

        @com.aliyun.core.annotation.NameInMap("scaling_config_enabled")
        private Boolean scalingConfigEnabled;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private AutoScaling(Builder builder) {
            this.eipBandwidth = builder.eipBandwidth;
            this.eipInternetChargeType = builder.eipInternetChargeType;
            this.enable = builder.enable;
            this.isBondEip = builder.isBondEip;
            this.maxInstances = builder.maxInstances;
            this.minInstances = builder.minInstances;
            this.priorityPolicy = builder.priorityPolicy;
            this.scalingConfig = builder.scalingConfig;
            this.scalingConfigEnabled = builder.scalingConfigEnabled;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoScaling create() {
            return builder().build();
        }

        /**
         * @return eipBandwidth
         */
        public Long getEipBandwidth() {
            return this.eipBandwidth;
        }

        /**
         * @return eipInternetChargeType
         */
        public String getEipInternetChargeType() {
            return this.eipInternetChargeType;
        }

        /**
         * @return enable
         */
        public Boolean getEnable() {
            return this.enable;
        }

        /**
         * @return isBondEip
         */
        public Boolean getIsBondEip() {
            return this.isBondEip;
        }

        /**
         * @return maxInstances
         */
        public Long getMaxInstances() {
            return this.maxInstances;
        }

        /**
         * @return minInstances
         */
        public Long getMinInstances() {
            return this.minInstances;
        }

        /**
         * @return priorityPolicy
         */
        public String getPriorityPolicy() {
            return this.priorityPolicy;
        }

        /**
         * @return scalingConfig
         */
        public ScalingConfig getScalingConfig() {
            return this.scalingConfig;
        }

        /**
         * @return scalingConfigEnabled
         */
        public Boolean getScalingConfigEnabled() {
            return this.scalingConfigEnabled;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Long eipBandwidth; 
            private String eipInternetChargeType; 
            private Boolean enable; 
            private Boolean isBondEip; 
            private Long maxInstances; 
            private Long minInstances; 
            private String priorityPolicy; 
            private ScalingConfig scalingConfig; 
            private Boolean scalingConfigEnabled; 
            private String type; 

            private Builder() {
            } 

            private Builder(AutoScaling model) {
                this.eipBandwidth = model.eipBandwidth;
                this.eipInternetChargeType = model.eipInternetChargeType;
                this.enable = model.enable;
                this.isBondEip = model.isBondEip;
                this.maxInstances = model.maxInstances;
                this.minInstances = model.minInstances;
                this.priorityPolicy = model.priorityPolicy;
                this.scalingConfig = model.scalingConfig;
                this.scalingConfigEnabled = model.scalingConfigEnabled;
                this.type = model.type;
            } 

            /**
             * <p>Elastic IP (EIP) のピーク帯域幅。有効な値: 1～100。単位: Mbit/s。</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder eipBandwidth(Long eipBandwidth) {
                this.eipBandwidth = eipBandwidth;
                return this;
            }

            /**
             * <p>EIP の課金方法。有効な値:</p>
             * <ul>
             * <li><code>PayByBandwidth</code>: 帯域幅課金。</li>
             * <li><code>PayByTraffic</code>: データ転送量課金。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PayByBandwidth</p>
             */
            public Builder eipInternetChargeType(String eipInternetChargeType) {
                this.eipInternetChargeType = eipInternetChargeType;
                return this;
            }

            /**
             * <p>auto scaling を有効にするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li><code>true</code>: ノードプールの auto scaling を有効にします。クラスターの容量計画がアプリケーション Pod のスケジューリング要件を満たせない場合、ACK は設定されたインスタンスの最小値と最大値に基づいてノードリソースを自動的にスケーリングします。Kubernetes 1.24 以降のクラスターでは、ジャストインタイム弾力性がデフォルトで有効になります。Kubernetes 1.24 より前のクラスターでは、auto scaling がデフォルトで有効になります。詳細については、「<a href="https://help.aliyun.com/document_detail/2746785.html">ノードの auto scaling</a>」を参照してください。</li>
             * <li><code>false</code>: auto scaling を無効にします。ACK は、設定された期待ノード数に基づいてノードプール内のノード数を調整し、常にノード数を期待値に維持します。
             * このパラメーターが false にセットされている場合、<code>auto_scaling</code> 内の他の構成パラメーターは効果を発揮しません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>EIP をバインドするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li><code>true</code>: EIP をバインドします。</li>
             * <li><code>false</code>: EIP をバインドしません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isBondEip(Boolean isBondEip) {
                this.isBondEip = isBondEip;
                return this;
            }

            /**
             * <p>既存のインスタンスを除く、ノードプール内のスケーラブルなインスタンスの最大値。</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxInstances(Long maxInstances) {
                this.maxInstances = maxInstances;
                return this;
            }

            /**
             * <p>既存のインスタンスを除く、ノードプール内のスケーラブルなインスタンスの最小値。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder minInstances(Long minInstances) {
                this.minInstances = minInstances;
                return this;
            }

            /**
             * <p>ノードプール内でのスケールアウトの優先ポリシー。有効な値: byInstanceType (ノードプールに渡されたインスタンスタイプの注文に基づいてスケールアウトします。ランクが高いほど優先度が高くなります)、byInstanceTypeFamily (ノードプールに渡されたインスタンスファミリーの注文に基づいてスケールアウトします。ランクが高いほど優先度が高くなります)、および none (優先ソートは実行されず、auto scaling コンポーネントがオンデマンドでインスタンスを選択します)。空の値または none は、優先ソートが実行されず、auto scaling コンポーネントがオンデマンドでインスタンスを選択することを示します。</p>
             * 
             * <strong>example:</strong>
             * <p>byInstanceType</p>
             */
            public Builder priorityPolicy(String priorityPolicy) {
                this.priorityPolicy = priorityPolicy;
                return this;
            }

            /**
             * <p>ノードプールレベルのスケールダウン構成。この構成は scaling_config_enabled が true にセットされている場合にのみ効果を発揮します。指定されていないサブフィールドは、auto scaling コンポーネントのグローバル構成を継承します。</p>
             */
            public Builder scalingConfig(ScalingConfig scalingConfig) {
                this.scalingConfig = scalingConfig;
                return this;
            }

            /**
             * <p>ノードプールレベルのスケーリング構成を有効にするかどうかを指定します。このパラメーターは scaling_config にのみ適用されます。</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder scalingConfigEnabled(Boolean scalingConfigEnabled) {
                this.scalingConfigEnabled = scalingConfigEnabled;
                return this;
            }

            /**
             * <p>auto scaling タイプ。auto scaling インスタンスタイプによって分類されます。有効な値:</p>
             * <ul>
             * <li><code>cpu</code>: スタンダードインスタンス。</li>
             * <li><code>gpu</code>: GPU アクセラレーションインスタンス。</li>
             * <li><code>gpushare</code>: 共有 GPU インスタンス。</li>
             * <li><code>spot</code>: スポットインスタンス。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>cpu</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public AutoScaling build() {
                return new AutoScaling(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class EfloNodeGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("auto_attach_enabled")
        private Boolean autoAttachEnabled;

        @com.aliyun.core.annotation.NameInMap("cluster_id")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("group_id")
        private String groupId;

        @com.aliyun.core.annotation.NameInMap("worker_ram_role_name")
        private String workerRamRoleName;

        private EfloNodeGroup(Builder builder) {
            this.autoAttachEnabled = builder.autoAttachEnabled;
            this.clusterId = builder.clusterId;
            this.groupId = builder.groupId;
            this.workerRamRoleName = builder.workerRamRoleName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EfloNodeGroup create() {
            return builder().build();
        }

        /**
         * @return autoAttachEnabled
         */
        public Boolean getAutoAttachEnabled() {
            return this.autoAttachEnabled;
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return groupId
         */
        public String getGroupId() {
            return this.groupId;
        }

        /**
         * @return workerRamRoleName
         */
        public String getWorkerRamRoleName() {
            return this.workerRamRoleName;
        }

        public static final class Builder {
            private Boolean autoAttachEnabled; 
            private String clusterId; 
            private String groupId; 
            private String workerRamRoleName; 

            private Builder() {
            } 

            private Builder(EfloNodeGroup model) {
                this.autoAttachEnabled = model.autoAttachEnabled;
                this.clusterId = model.clusterId;
                this.groupId = model.groupId;
                this.workerRamRoleName = model.workerRamRoleName;
            } 

            /**
             * <p>Lingjun ノードプールで自動追加が有効かどうかを示します。</p>
             */
            public Builder autoAttachEnabled(Boolean autoAttachEnabled) {
                this.autoAttachEnabled = autoAttachEnabled;
                return this;
            }

            /**
             * <p>Lingjun クラスターの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>i113790071760688002461</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>Lingjun グループの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>i128147721760688002463</p>
             */
            public Builder groupId(String groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * <p>Lingjun ノードプールで使用される作業 RAM ロール。</p>
             */
            public Builder workerRamRoleName(String workerRamRoleName) {
                this.workerRamRoleName = workerRamRoleName;
                return this;
            }

            public EfloNodeGroup build() {
                return new EfloNodeGroup(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class InterconnectConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bandwidth")
        private Long bandwidth;

        @com.aliyun.core.annotation.NameInMap("ccn_id")
        private String ccnId;

        @com.aliyun.core.annotation.NameInMap("ccn_region_id")
        private String ccnRegionId;

        @com.aliyun.core.annotation.NameInMap("cen_id")
        private String cenId;

        @com.aliyun.core.annotation.NameInMap("improved_period")
        private String improvedPeriod;

        private InterconnectConfig(Builder builder) {
            this.bandwidth = builder.bandwidth;
            this.ccnId = builder.ccnId;
            this.ccnRegionId = builder.ccnRegionId;
            this.cenId = builder.cenId;
            this.improvedPeriod = builder.improvedPeriod;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InterconnectConfig create() {
            return builder().build();
        }

        /**
         * @return bandwidth
         */
        public Long getBandwidth() {
            return this.bandwidth;
        }

        /**
         * @return ccnId
         */
        public String getCcnId() {
            return this.ccnId;
        }

        /**
         * @return ccnRegionId
         */
        public String getCcnRegionId() {
            return this.ccnRegionId;
        }

        /**
         * @return cenId
         */
        public String getCenId() {
            return this.cenId;
        }

        /**
         * @return improvedPeriod
         */
        public String getImprovedPeriod() {
            return this.improvedPeriod;
        }

        public static final class Builder {
            private Long bandwidth; 
            private String ccnId; 
            private String ccnRegionId; 
            private String cenId; 
            private String improvedPeriod; 

            private Builder() {
            } 

            private Builder(InterconnectConfig model) {
                this.bandwidth = model.bandwidth;
                this.ccnId = model.ccnId;
                this.ccnRegionId = model.ccnRegionId;
                this.cenId = model.cenId;
                this.improvedPeriod = model.improvedPeriod;
            } 

            /**
             * <p><strong>[非推奨]</strong></p>
             * <p>エッジ最適化ノードプールのネットワーク帯域幅 (Mbit/s)。</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder bandwidth(Long bandwidth) {
                this.bandwidth = bandwidth;
                return this;
            }

            /**
             * <p><strong>[非推奨]</strong></p>
             * <p>エッジ最適化ノードプールにアタッチされた Cloud Connect Network (CCN) のインスタンス ID。</p>
             * 
             * <strong>example:</strong>
             * <p>ccn-qm5i0i0q9yi*******</p>
             */
            public Builder ccnId(String ccnId) {
                this.ccnId = ccnId;
                return this;
            }

            /**
             * <p><strong>[非推奨]</strong></p>
             * <p>エッジ最適化ノードプールにバインドされた CCN インスタンスのリージョン。</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder ccnRegionId(String ccnRegionId) {
                this.ccnRegionId = ccnRegionId;
                return this;
            }

            /**
             * <p><strong>[非推奨]</strong></p>
             * <p>エッジ最適化ノードプールにアタッチされた Cloud Enterprise Network (CEN) のインスタンス ID。</p>
             * 
             * <strong>example:</strong>
             * <p>cen-ey9k9nfhz0f*******</p>
             */
            public Builder cenId(String cenId) {
                this.cenId = cenId;
                return this;
            }

            /**
             * <p><strong>[非推奨]</strong></p>
             * <p>エッジ最適化ノードプールのサブスクリプション期間 (月)。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder improvedPeriod(String improvedPeriod) {
                this.improvedPeriod = improvedPeriod;
                return this;
            }

            public InterconnectConfig build() {
                return new InterconnectConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class KubernetesConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cms_enabled")
        private Boolean cmsEnabled;

        @com.aliyun.core.annotation.NameInMap("cpu_policy")
        private String cpuPolicy;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.List<Tag> labels;

        @com.aliyun.core.annotation.NameInMap("node_name_mode")
        private String nodeNameMode;

        @com.aliyun.core.annotation.NameInMap("pre_user_data")
        private String preUserData;

        @com.aliyun.core.annotation.NameInMap("runtime")
        private String runtime;

        @com.aliyun.core.annotation.NameInMap("runtime_version")
        private String runtimeVersion;

        @com.aliyun.core.annotation.NameInMap("taints")
        private java.util.List<Taint> taints;

        @com.aliyun.core.annotation.NameInMap("unschedulable")
        private Boolean unschedulable;

        @com.aliyun.core.annotation.NameInMap("user_data")
        private String userData;

        private KubernetesConfig(Builder builder) {
            this.cmsEnabled = builder.cmsEnabled;
            this.cpuPolicy = builder.cpuPolicy;
            this.labels = builder.labels;
            this.nodeNameMode = builder.nodeNameMode;
            this.preUserData = builder.preUserData;
            this.runtime = builder.runtime;
            this.runtimeVersion = builder.runtimeVersion;
            this.taints = builder.taints;
            this.unschedulable = builder.unschedulable;
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static KubernetesConfig create() {
            return builder().build();
        }

        /**
         * @return cmsEnabled
         */
        public Boolean getCmsEnabled() {
            return this.cmsEnabled;
        }

        /**
         * @return cpuPolicy
         */
        public String getCpuPolicy() {
            return this.cpuPolicy;
        }

        /**
         * @return labels
         */
        public java.util.List<Tag> getLabels() {
            return this.labels;
        }

        /**
         * @return nodeNameMode
         */
        public String getNodeNameMode() {
            return this.nodeNameMode;
        }

        /**
         * @return preUserData
         */
        public String getPreUserData() {
            return this.preUserData;
        }

        /**
         * @return runtime
         */
        public String getRuntime() {
            return this.runtime;
        }

        /**
         * @return runtimeVersion
         */
        public String getRuntimeVersion() {
            return this.runtimeVersion;
        }

        /**
         * @return taints
         */
        public java.util.List<Taint> getTaints() {
            return this.taints;
        }

        /**
         * @return unschedulable
         */
        public Boolean getUnschedulable() {
            return this.unschedulable;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private Boolean cmsEnabled; 
            private String cpuPolicy; 
            private java.util.List<Tag> labels; 
            private String nodeNameMode; 
            private String preUserData; 
            private String runtime; 
            private String runtimeVersion; 
            private java.util.List<Taint> taints; 
            private Boolean unschedulable; 
            private String userData; 

            private Builder() {
            } 

            private Builder(KubernetesConfig model) {
                this.cmsEnabled = model.cmsEnabled;
                this.cpuPolicy = model.cpuPolicy;
                this.labels = model.labels;
                this.nodeNameMode = model.nodeNameMode;
                this.preUserData = model.preUserData;
                this.runtime = model.runtime;
                this.runtimeVersion = model.runtimeVersion;
                this.taints = model.taints;
                this.unschedulable = model.unschedulable;
                this.userData = model.userData;
            } 

            /**
             * <p>ECS ノードに CloudMonitor をインストールするかどうかを指定します。インストール後、CloudMonitor コンソールで作成された ECS インスタンスのモニタリング情報のビューを確認できます。推奨。有効な値:</p>
             * <ul>
             * <li>true: ECS ノードに CloudMonitor をインストールします。</li>
             * <li>false: ECS ノードに CloudMonitor をインストールしません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder cmsEnabled(Boolean cmsEnabled) {
                this.cmsEnabled = cmsEnabled;
                return this;
            }

            /**
             * <p>ノードの CPU 管理ポリシー。クラスターバージョンが 1.12.6 以降の場合、次の 2 つのポリシーがサポートされています。</p>
             * <ul>
             * <li>static: 静的ポリシー。ノード上の特定のリソース特性を持つ Pod の CPU アフィニティと排他性を強化できます。</li>
             * <li>none: 既存のデフォルト CPU アフィニティスキームが有効であることを示します。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>none</p>
             */
            public Builder cpuPolicy(String cpuPolicy) {
                this.cpuPolicy = cpuPolicy;
                return this;
            }

            /**
             * <p>ノードのタグ。</p>
             */
            public Builder labels(java.util.List<Tag> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>カスタムノード名。</p>
             * <p>ノード名は、プレフィックス + ノード IP アドレスの部分文字列 + サフィックスの 3 つの部分で構成されます。</p>
             * <ul>
             * <li>プレフィックスとサフィックスは、ドット (.) で区切られた 1 つ以上の部分で構成できます。各部分には、小文字、数字、ハイフン (-) を含めることができます。ノード名は、小文字または数字で始まり、小文字または数字で終わる必要があります。</li>
             * <li>IP アドレスの部分文字列の長さは、ノード IP アドレスの末尾から切り捨てられる桁数を指します。有効な値: 5 ～ 12。</li>
             * </ul>
             * <p>たとえば、ノード IP アドレスが 192.168.0.55 で、指定されたプレフィックスが aliyun.com、IP アドレスの部分文字列の長さが 5、サフィックスが test の場合、ノード名は aliyun.com00055test になります。</p>
             * 
             * <strong>example:</strong>
             * <p>aliyun.com192.XX.YY.55test</p>
             */
            public Builder nodeNameMode(String nodeNameMode) {
                this.nodeNameMode = nodeNameMode;
                return this;
            }

            /**
             * <p>ノードプールの事前カスタムデータ。ノードの初期化前に実行されるスクリプトを指します。詳細については、「<a href="https://help.aliyun.com/document_detail/49121.html">インスタンスユーザーデータの生成</a>」を参照してください。</p>
             * 
             * <strong>example:</strong>
             * <p>dGhpcyBpcyBhIGV4YW1wbGU</p>
             */
            public Builder preUserData(String preUserData) {
                this.preUserData = preUserData;
                return this;
            }

            /**
             * <p>コンテナランタイムの名前。ACK は次の 3 つのコンテナランタイムをサポートしています。</p>
             * <ul>
             * <li>containerd: 推奨。すべてのクラスターバージョンでサポートされています。</li>
             * <li>Sandboxed-Container.runv: より高い隔離を提供するサンドボックスコンテナ。バージョン 1.31 以前のクラスターでサポートされています。</li>
             * <li>docker: 保守終了。バージョン 1.22 以前のクラスターでサポートされています。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>containerd</p>
             */
            public Builder runtime(String runtime) {
                this.runtime = runtime;
                return this;
            }

            /**
             * <p>コンテナランタイムのバージョン。</p>
             * 
             * <strong>example:</strong>
             * <p>1.6.38</p>
             */
            public Builder runtimeVersion(String runtimeVersion) {
                this.runtimeVersion = runtimeVersion;
                return this;
            }

            /**
             * <p>ノードの Taint 情報。Taint と Toleration は連携して機能し、Pod が不適切なノードにスケジューリングされたりエビクションされたりするのを防ぎます。詳細については、「<a href="https://kubernetes.io/zh/docs/concepts/scheduling-eviction/taint-and-toleration/">Taint と Toleration</a>」を参照してください。</p>
             */
            public Builder taints(java.util.List<Taint> taints) {
                this.taints = taints;
                return this;
            }

            /**
             * <p>スケールアウト後にノードがスケジュール不可になるかどうかを指定します。</p>
             * <ul>
             * <li><p>true: スケジュール不可。</p>
             * </li>
             * <li><p>false: スケジュール可能。</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder unschedulable(Boolean unschedulable) {
                this.unschedulable = unschedulable;
                return this;
            }

            /**
             * <p>ノードプールのカスタムデータ。ノードの初期化後に実行されるスクリプトを指します。詳細については、「<a href="https://help.aliyun.com/document_detail/49121.html">インスタンスユーザーデータの生成</a>」を参照してください。</p>
             * 
             * <strong>example:</strong>
             * <p>IyEvYmluL3NoCmVjaG8gIkhlbGxvIEFDSyEi</p>
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            public KubernetesConfig build() {
                return new KubernetesConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class AutoRepairPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("approval_required")
        private Boolean approvalRequired;

        @com.aliyun.core.annotation.NameInMap("auto_repair_policy_id")
        private String autoRepairPolicyId;

        @com.aliyun.core.annotation.NameInMap("max_parallel_repairing_nodes")
        private String maxParallelRepairingNodes;

        @com.aliyun.core.annotation.NameInMap("max_unhealthy_nodes_threshold")
        private String maxUnhealthyNodesThreshold;

        @com.aliyun.core.annotation.NameInMap("restart_node")
        private Boolean restartNode;

        private AutoRepairPolicy(Builder builder) {
            this.approvalRequired = builder.approvalRequired;
            this.autoRepairPolicyId = builder.autoRepairPolicyId;
            this.maxParallelRepairingNodes = builder.maxParallelRepairingNodes;
            this.maxUnhealthyNodesThreshold = builder.maxUnhealthyNodesThreshold;
            this.restartNode = builder.restartNode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoRepairPolicy create() {
            return builder().build();
        }

        /**
         * @return approvalRequired
         */
        public Boolean getApprovalRequired() {
            return this.approvalRequired;
        }

        /**
         * @return autoRepairPolicyId
         */
        public String getAutoRepairPolicyId() {
            return this.autoRepairPolicyId;
        }

        /**
         * @return maxParallelRepairingNodes
         */
        public String getMaxParallelRepairingNodes() {
            return this.maxParallelRepairingNodes;
        }

        /**
         * @return maxUnhealthyNodesThreshold
         */
        public String getMaxUnhealthyNodesThreshold() {
            return this.maxUnhealthyNodesThreshold;
        }

        /**
         * @return restartNode
         */
        public Boolean getRestartNode() {
            return this.restartNode;
        }

        public static final class Builder {
            private Boolean approvalRequired; 
            private String autoRepairPolicyId; 
            private String maxParallelRepairingNodes; 
            private String maxUnhealthyNodesThreshold; 
            private Boolean restartNode; 

            private Builder() {
            } 

            private Builder(AutoRepairPolicy model) {
                this.approvalRequired = model.approvalRequired;
                this.autoRepairPolicyId = model.autoRepairPolicyId;
                this.maxParallelRepairingNodes = model.maxParallelRepairingNodes;
                this.maxUnhealthyNodesThreshold = model.maxUnhealthyNodesThreshold;
                this.restartNode = model.restartNode;
            } 

            /**
             * <p>ノードの修復に手動での承認が必要かどうかを指定します。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder approvalRequired(Boolean approvalRequired) {
                this.approvalRequired = approvalRequired;
                return this;
            }

            /**
             * <p>自動修復ポリシーの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>r-xxxxxxxxxx</p>
             */
            public Builder autoRepairPolicyId(String autoRepairPolicyId) {
                this.autoRepairPolicyId = autoRepairPolicyId;
                return this;
            }

            /**
             * <p>ノードプール内に多数の異常なノードが存在する場合に同時に修復できるノードの最大数または割合。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maxParallelRepairingNodes(String maxParallelRepairingNodes) {
                this.maxParallelRepairingNodes = maxParallelRepairingNodes;
                return this;
            }

            /**
             * <p>自動修復のサーキットブレーカーしきい値。失敗したノードの数または割合がこのしきい値を超えると、自動修復プロセスはサーキットブレーカー状態に入り、新しい自動修復アクションの開始を停止します。</p>
             * 
             * <strong>example:</strong>
             * <p>10%</p>
             */
            public Builder maxUnhealthyNodesThreshold(String maxUnhealthyNodesThreshold) {
                this.maxUnhealthyNodesThreshold = maxUnhealthyNodesThreshold;
                return this;
            }

            /**
             * <p>ノードの再起動を許可するかどうかを指定します。このパラメーターは、auto_repair が true に設定されている場合にのみ効果を発揮します。有効な値:</p>
             * <ul>
             * <li>true: ノードの再起動を許可します。</li>
             * <li>false: ノードの再起動を許可しません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder restartNode(Boolean restartNode) {
                this.restartNode = restartNode;
                return this;
            }

            public AutoRepairPolicy build() {
                return new AutoRepairPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class AutoUpgradePolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("auto_upgrade_kubelet")
        private Boolean autoUpgradeKubelet;

        private AutoUpgradePolicy(Builder builder) {
            this.autoUpgradeKubelet = builder.autoUpgradeKubelet;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoUpgradePolicy create() {
            return builder().build();
        }

        /**
         * @return autoUpgradeKubelet
         */
        public Boolean getAutoUpgradeKubelet() {
            return this.autoUpgradeKubelet;
        }

        public static final class Builder {
            private Boolean autoUpgradeKubelet; 

            private Builder() {
            } 

            private Builder(AutoUpgradePolicy model) {
                this.autoUpgradeKubelet = model.autoUpgradeKubelet;
            } 

            /**
             * <p>kubelet の自動スペックアップを許可するかどうかを指定します。このパラメーターは、auto_upgrade が true に設定されている場合にのみ効果を発揮します。有効な値:</p>
             * <ul>
             * <li>true: kubelet の自動スペックアップを許可します。</li>
             * <li>false: kubelet の自動スペックアップを許可しません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoUpgradeKubelet(Boolean autoUpgradeKubelet) {
                this.autoUpgradeKubelet = autoUpgradeKubelet;
                return this;
            }

            public AutoUpgradePolicy build() {
                return new AutoUpgradePolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class AutoVulFixPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("exclude_packages")
        private String excludePackages;

        @com.aliyun.core.annotation.NameInMap("restart_node")
        private Boolean restartNode;

        @com.aliyun.core.annotation.NameInMap("vul_level")
        private String vulLevel;

        private AutoVulFixPolicy(Builder builder) {
            this.excludePackages = builder.excludePackages;
            this.restartNode = builder.restartNode;
            this.vulLevel = builder.vulLevel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoVulFixPolicy create() {
            return builder().build();
        }

        /**
         * @return excludePackages
         */
        public String getExcludePackages() {
            return this.excludePackages;
        }

        /**
         * @return restartNode
         */
        public Boolean getRestartNode() {
            return this.restartNode;
        }

        /**
         * @return vulLevel
         */
        public String getVulLevel() {
            return this.vulLevel;
        }

        public static final class Builder {
            private String excludePackages; 
            private Boolean restartNode; 
            private String vulLevel; 

            private Builder() {
            } 

            private Builder(AutoVulFixPolicy model) {
                this.excludePackages = model.excludePackages;
                this.restartNode = model.restartNode;
                this.vulLevel = model.vulLevel;
            } 

            /**
             * <p>脆弱性修復中に除外するパッケージ。</p>
             * 
             * <strong>example:</strong>
             * <p>kernel</p>
             */
            public Builder excludePackages(String excludePackages) {
                this.excludePackages = excludePackages;
                return this;
            }

            /**
             * <p>ノードの再起動を許可するかどうかを指定します。このパラメーターは、auto_vul_fix が true に設定されている場合にのみ効果を発揮します。有効な値:</p>
             * <ul>
             * <li>true: ノードの再起動を許可します。</li>
             * <li>false: ノードの再起動を許可しません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder restartNode(Boolean restartNode) {
                this.restartNode = restartNode;
                return this;
            }

            /**
             * <p>自動修復が許可される脆弱性レベル。カンマで区切ります。有効な値:</p>
             * <ul>
             * <li>asap: 高</li>
             * <li>later: 中間</li>
             * <li>nntf: 低</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>asap,nntf</p>
             */
            public Builder vulLevel(String vulLevel) {
                this.vulLevel = vulLevel;
                return this;
            }

            public AutoVulFixPolicy build() {
                return new AutoVulFixPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class UpgradeConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("auto_upgrade")
        private Boolean autoUpgrade;

        @com.aliyun.core.annotation.NameInMap("max_unavailable")
        private Long maxUnavailable;

        @com.aliyun.core.annotation.NameInMap("surge")
        private Long surge;

        @com.aliyun.core.annotation.NameInMap("surge_percentage")
        private Long surgePercentage;

        private UpgradeConfig(Builder builder) {
            this.autoUpgrade = builder.autoUpgrade;
            this.maxUnavailable = builder.maxUnavailable;
            this.surge = builder.surge;
            this.surgePercentage = builder.surgePercentage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpgradeConfig create() {
            return builder().build();
        }

        /**
         * @return autoUpgrade
         */
        public Boolean getAutoUpgrade() {
            return this.autoUpgrade;
        }

        /**
         * @return maxUnavailable
         */
        public Long getMaxUnavailable() {
            return this.maxUnavailable;
        }

        /**
         * @return surge
         */
        public Long getSurge() {
            return this.surge;
        }

        /**
         * @return surgePercentage
         */
        public Long getSurgePercentage() {
            return this.surgePercentage;
        }

        public static final class Builder {
            private Boolean autoUpgrade; 
            private Long maxUnavailable; 
            private Long surge; 
            private Long surgePercentage; 

            private Builder() {
            } 

            private Builder(UpgradeConfig model) {
                this.autoUpgrade = model.autoUpgrade;
                this.maxUnavailable = model.maxUnavailable;
                this.surge = model.surge;
                this.surgePercentage = model.surgePercentage;
            } 

            /**
             * <p>自動スペックアップを有効にするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>true: 自動スペックアップを有効にします。</li>
             * <li>false: 自動スペックアップを無効にします。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoUpgrade(Boolean autoUpgrade) {
                this.autoUpgrade = autoUpgrade;
                return this;
            }

            /**
             * <p>使用不可ノードの最大数。有効な値: 1～1000。</p>
             * <p>デフォルト値: 1。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maxUnavailable(Long maxUnavailable) {
                this.maxUnavailable = maxUnavailable;
                return this;
            }

            /**
             * <p>追加ノードの数。このパラメーターまたは surge_percentage のいずれかを指定する必要があります。</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder surge(Long surge) {
                this.surge = surge;
                return this;
            }

            /**
             * <p>追加ノードの割合。このパラメーターまたは surge のいずれかを指定する必要があります。追加ノードの数は、追加ノードの割合にノードの総数を乗じて計算されます。たとえば、追加ノードの割合が 50% に設定され、ノードの総数が 6 の場合、生成される追加ノードの数は 3 (50% × 6) になります。</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder surgePercentage(Long surgePercentage) {
                this.surgePercentage = surgePercentage;
                return this;
            }

            public UpgradeConfig build() {
                return new UpgradeConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class Management extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("auto_fault_diagnosis")
        private Boolean autoFaultDiagnosis;

        @com.aliyun.core.annotation.NameInMap("auto_repair")
        private Boolean autoRepair;

        @com.aliyun.core.annotation.NameInMap("auto_repair_policy")
        private AutoRepairPolicy autoRepairPolicy;

        @com.aliyun.core.annotation.NameInMap("auto_upgrade")
        private Boolean autoUpgrade;

        @com.aliyun.core.annotation.NameInMap("auto_upgrade_policy")
        private AutoUpgradePolicy autoUpgradePolicy;

        @com.aliyun.core.annotation.NameInMap("auto_vul_fix")
        private Boolean autoVulFix;

        @com.aliyun.core.annotation.NameInMap("auto_vul_fix_policy")
        private AutoVulFixPolicy autoVulFixPolicy;

        @com.aliyun.core.annotation.NameInMap("drift_enabled")
        private Boolean driftEnabled;

        @com.aliyun.core.annotation.NameInMap("enable")
        private Boolean enable;

        @com.aliyun.core.annotation.NameInMap("upgrade_config")
        private UpgradeConfig upgradeConfig;

        private Management(Builder builder) {
            this.autoFaultDiagnosis = builder.autoFaultDiagnosis;
            this.autoRepair = builder.autoRepair;
            this.autoRepairPolicy = builder.autoRepairPolicy;
            this.autoUpgrade = builder.autoUpgrade;
            this.autoUpgradePolicy = builder.autoUpgradePolicy;
            this.autoVulFix = builder.autoVulFix;
            this.autoVulFixPolicy = builder.autoVulFixPolicy;
            this.driftEnabled = builder.driftEnabled;
            this.enable = builder.enable;
            this.upgradeConfig = builder.upgradeConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Management create() {
            return builder().build();
        }

        /**
         * @return autoFaultDiagnosis
         */
        public Boolean getAutoFaultDiagnosis() {
            return this.autoFaultDiagnosis;
        }

        /**
         * @return autoRepair
         */
        public Boolean getAutoRepair() {
            return this.autoRepair;
        }

        /**
         * @return autoRepairPolicy
         */
        public AutoRepairPolicy getAutoRepairPolicy() {
            return this.autoRepairPolicy;
        }

        /**
         * @return autoUpgrade
         */
        public Boolean getAutoUpgrade() {
            return this.autoUpgrade;
        }

        /**
         * @return autoUpgradePolicy
         */
        public AutoUpgradePolicy getAutoUpgradePolicy() {
            return this.autoUpgradePolicy;
        }

        /**
         * @return autoVulFix
         */
        public Boolean getAutoVulFix() {
            return this.autoVulFix;
        }

        /**
         * @return autoVulFixPolicy
         */
        public AutoVulFixPolicy getAutoVulFixPolicy() {
            return this.autoVulFixPolicy;
        }

        /**
         * @return driftEnabled
         */
        public Boolean getDriftEnabled() {
            return this.driftEnabled;
        }

        /**
         * @return enable
         */
        public Boolean getEnable() {
            return this.enable;
        }

        /**
         * @return upgradeConfig
         */
        public UpgradeConfig getUpgradeConfig() {
            return this.upgradeConfig;
        }

        public static final class Builder {
            private Boolean autoFaultDiagnosis; 
            private Boolean autoRepair; 
            private AutoRepairPolicy autoRepairPolicy; 
            private Boolean autoUpgrade; 
            private AutoUpgradePolicy autoUpgradePolicy; 
            private Boolean autoVulFix; 
            private AutoVulFixPolicy autoVulFixPolicy; 
            private Boolean driftEnabled; 
            private Boolean enable; 
            private UpgradeConfig upgradeConfig; 

            private Builder() {
            } 

            private Builder(Management model) {
                this.autoFaultDiagnosis = model.autoFaultDiagnosis;
                this.autoRepair = model.autoRepair;
                this.autoRepairPolicy = model.autoRepairPolicy;
                this.autoUpgrade = model.autoUpgrade;
                this.autoUpgradePolicy = model.autoUpgradePolicy;
                this.autoVulFix = model.autoVulFix;
                this.autoVulFixPolicy = model.autoVulFixPolicy;
                this.driftEnabled = model.driftEnabled;
                this.enable = model.enable;
                this.upgradeConfig = model.upgradeConfig;
            } 

            /**
             * <p>ノードの自動修復のために Elastic Compute Service (ECS) の障害検出を有効にするかどうかを指定します。</p>
             */
            public Builder autoFaultDiagnosis(Boolean autoFaultDiagnosis) {
                this.autoFaultDiagnosis = autoFaultDiagnosis;
                return this;
            }

            /**
             * <p>自動修復を有効にするかどうかを指定します。このパラメーターは、enable が true に設定されている場合にのみ効果を発揮します。有効な値:</p>
             * <ul>
             * <li>true: 自動修復を有効にします。</li>
             * <li>false: 自動修復を無効にします。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoRepair(Boolean autoRepair) {
                this.autoRepair = autoRepair;
                return this;
            }

            /**
             * <p>ノードの自動修復ポリシー。</p>
             */
            public Builder autoRepairPolicy(AutoRepairPolicy autoRepairPolicy) {
                this.autoRepairPolicy = autoRepairPolicy;
                return this;
            }

            /**
             * <p>ノードを自動的にスペックアップするかどうかを指定します。このパラメーターは、enable が true に設定されている場合にのみ効果を発揮します。有効な値:</p>
             * <ul>
             * <li>true: 自動スペックアップを有効にします。</li>
             * <li>false: 自動スペックアップを無効にします。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoUpgrade(Boolean autoUpgrade) {
                this.autoUpgrade = autoUpgrade;
                return this;
            }

            /**
             * <p>自動スペックアップポリシー。</p>
             */
            public Builder autoUpgradePolicy(AutoUpgradePolicy autoUpgradePolicy) {
                this.autoUpgradePolicy = autoUpgradePolicy;
                return this;
            }

            /**
             * <p>Common Vulnerabilities and Exposures (CVE) を自動的に修復するかどうかを指定します。このパラメーターは、enable が true に設定されている場合にのみ効果を発揮します。有効な値:</p>
             * <ul>
             * <li>true: CVE を自動的に修復します。</li>
             * <li>false: CVE を自動的に修復しません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoVulFix(Boolean autoVulFix) {
                this.autoVulFix = autoVulFix;
                return this;
            }

            /**
             * <p>CVE を自動的に修復するためのポリシー。</p>
             */
            public Builder autoVulFixPolicy(AutoVulFixPolicy autoVulFixPolicy) {
                this.autoVulFixPolicy = autoVulFixPolicy;
                return this;
            }

            /**
             * <p>ノードローテーションを有効にするかどうかを指定します。この特徴はインテリジェントマネージドノードプールでのみサポートされており、デフォルトで有効になっています。通常のノードプールではサポートされていません。</p>
             */
            public Builder driftEnabled(Boolean driftEnabled) {
                this.driftEnabled = driftEnabled;
                return this;
            }

            /**
             * <p>マネージドノードプールを有効にするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>true: マネージドノードプールを有効にします。</li>
             * <li>false: マネージドノードプールを有効にしません。その他の関連構成は、enable が true に設定されている場合にのみ効果を発揮します。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enable(Boolean enable) {
                this.enable = enable;
                return this;
            }

            /**
             * <p>自動スペックアップの構成。このパラメーターは、enable が true に設定されている場合にのみ効果を発揮します。</p>
             */
            public Builder upgradeConfig(UpgradeConfig upgradeConfig) {
                this.upgradeConfig = upgradeConfig;
                return this;
            }

            public Management build() {
                return new Management(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class Envs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Envs(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Envs create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(Envs model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>環境変数の名前。</p>
             * 
             * <strong>example:</strong>
             * <p>LOG_LEVEL</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>環境変数の値。</p>
             * 
             * <strong>example:</strong>
             * <p>info</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Envs build() {
                return new Envs(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class Config extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("custom_config")
        private java.util.Map<String, ?> customConfig;

        @com.aliyun.core.annotation.NameInMap("envs")
        private java.util.List<Envs> envs;

        private Config(Builder builder) {
            this.customConfig = builder.customConfig;
            this.envs = builder.envs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Config create() {
            return builder().build();
        }

        /**
         * @return customConfig
         */
        public java.util.Map<String, ?> getCustomConfig() {
            return this.customConfig;
        }

        /**
         * @return envs
         */
        public java.util.List<Envs> getEnvs() {
            return this.envs;
        }

        public static final class Builder {
            private java.util.Map<String, ?> customConfig; 
            private java.util.List<Envs> envs; 

            private Builder() {
            } 

            private Builder(Config model) {
                this.customConfig = model.customConfig;
                this.envs = model.envs;
            } 

            /**
             * <p>ノードコンポーネントのカスタム構成。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cpuManagerPolicy&quot;:&quot;static&quot;}</p>
             */
            public Builder customConfig(java.util.Map<String, ?> customConfig) {
                this.customConfig = customConfig;
                return this;
            }

            /**
             * <p>ノードコンポーネントの環境変数。</p>
             */
            public Builder envs(java.util.List<Envs> envs) {
                this.envs = envs;
                return this;
            }

            public Config build() {
                return new Config(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class NodeComponents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("config")
        private Config config;

        @com.aliyun.core.annotation.NameInMap("config_revision")
        private String configRevision;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private NodeComponents(Builder builder) {
            this.config = builder.config;
            this.configRevision = builder.configRevision;
            this.name = builder.name;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeComponents create() {
            return builder().build();
        }

        /**
         * @return config
         */
        public Config getConfig() {
            return this.config;
        }

        /**
         * @return configRevision
         */
        public String getConfigRevision() {
            return this.configRevision;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private Config config; 
            private String configRevision; 
            private String name; 
            private String version; 

            private Builder() {
            } 

            private Builder(NodeComponents model) {
                this.config = model.config;
                this.configRevision = model.configRevision;
                this.name = model.name;
                this.version = model.version;
            } 

            /**
             * <p>ノードコンポーネントの構成。</p>
             */
            public Builder config(Config config) {
                this.config = config;
                return this;
            }

            /**
             * <p>ノードコンポーネントのカスタム構成のバージョン番号。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder configRevision(String configRevision) {
                this.configRevision = configRevision;
                return this;
            }

            /**
             * <p>ノードコンポーネントの名前。</p>
             * 
             * <strong>example:</strong>
             * <p>kubelet</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>ノードコンポーネントのバージョン。</p>
             * 
             * <strong>example:</strong>
             * <p>1.33.3-aliyun.1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public NodeComponents build() {
                return new NodeComponents(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class NodeOsConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hugepage")
        private Hugepage hugepage;

        @com.aliyun.core.annotation.NameInMap("sysctl")
        private java.util.Map<String, ?> sysctl;

        private NodeOsConfig(Builder builder) {
            this.hugepage = builder.hugepage;
            this.sysctl = builder.sysctl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeOsConfig create() {
            return builder().build();
        }

        /**
         * @return hugepage
         */
        public Hugepage getHugepage() {
            return this.hugepage;
        }

        /**
         * @return sysctl
         */
        public java.util.Map<String, ?> getSysctl() {
            return this.sysctl;
        }

        public static final class Builder {
            private Hugepage hugepage; 
            private java.util.Map<String, ?> sysctl; 

            private Builder() {
            } 

            private Builder(NodeOsConfig model) {
                this.hugepage = model.hugepage;
                this.sysctl = model.sysctl;
            } 

            /**
             * <p>Hugepage 構成。</p>
             */
            public Builder hugepage(Hugepage hugepage) {
                this.hugepage = hugepage;
                return this;
            }

            /**
             * <p>sysctl カーネルパラメーター設定。</p>
             */
            public Builder sysctl(java.util.Map<String, ?> sysctl) {
                this.sysctl = sysctl;
                return this;
            }

            public NodeOsConfig build() {
                return new NodeOsConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class NodeConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("kubelet_configuration")
        private KubeletConfig kubeletConfiguration;

        @com.aliyun.core.annotation.NameInMap("node_os_config")
        private NodeOsConfig nodeOsConfig;

        private NodeConfig(Builder builder) {
            this.kubeletConfiguration = builder.kubeletConfiguration;
            this.nodeOsConfig = builder.nodeOsConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeConfig create() {
            return builder().build();
        }

        /**
         * @return kubeletConfiguration
         */
        public KubeletConfig getKubeletConfiguration() {
            return this.kubeletConfiguration;
        }

        /**
         * @return nodeOsConfig
         */
        public NodeOsConfig getNodeOsConfig() {
            return this.nodeOsConfig;
        }

        public static final class Builder {
            private KubeletConfig kubeletConfiguration; 
            private NodeOsConfig nodeOsConfig; 

            private Builder() {
            } 

            private Builder(NodeConfig model) {
                this.kubeletConfiguration = model.kubeletConfiguration;
                this.nodeOsConfig = model.nodeOsConfig;
            } 

            /**
             * <p>Kubelet のパラメータ設定。</p>
             */
            public Builder kubeletConfiguration(KubeletConfig kubeletConfiguration) {
                this.kubeletConfiguration = kubeletConfiguration;
                return this;
            }

            /**
             * <p>ノードのオペレーティングシステム構成。</p>
             */
            public Builder nodeOsConfig(NodeOsConfig nodeOsConfig) {
                this.nodeOsConfig = nodeOsConfig;
                return this;
            }

            public NodeConfig build() {
                return new NodeConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class NodepoolInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("created")
        private String created;

        @com.aliyun.core.annotation.NameInMap("is_default")
        private Boolean isDefault;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("nodepool_id")
        private String nodepoolId;

        @com.aliyun.core.annotation.NameInMap("region_id")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("resource_group_id")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("updated")
        private String updated;

        private NodepoolInfo(Builder builder) {
            this.created = builder.created;
            this.isDefault = builder.isDefault;
            this.name = builder.name;
            this.nodepoolId = builder.nodepoolId;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.type = builder.type;
            this.updated = builder.updated;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodepoolInfo create() {
            return builder().build();
        }

        /**
         * @return created
         */
        public String getCreated() {
            return this.created;
        }

        /**
         * @return isDefault
         */
        public Boolean getIsDefault() {
            return this.isDefault;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nodepoolId
         */
        public String getNodepoolId() {
            return this.nodepoolId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return updated
         */
        public String getUpdated() {
            return this.updated;
        }

        public static final class Builder {
            private String created; 
            private Boolean isDefault; 
            private String name; 
            private String nodepoolId; 
            private String regionId; 
            private String resourceGroupId; 
            private String type; 
            private String updated; 

            private Builder() {
            } 

            private Builder(NodepoolInfo model) {
                this.created = model.created;
                this.isDefault = model.isDefault;
                this.name = model.name;
                this.nodepoolId = model.nodepoolId;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.type = model.type;
                this.updated = model.updated;
            } 

            /**
             * <p>ノードプールが作成された時間。</p>
             * 
             * <strong>example:</strong>
             * <p>2025-04-10T14:25:37.285530433+08:00</p>
             */
            public Builder created(String created) {
                this.created = created;
                return this;
            }

            /**
             * <p>ノードプールがデフォルトノードプールであるかどうかを示します。通常、クラスターにはデフォルトノードプールが 1 つだけ存在します。有効な値:</p>
             * <ul>
             * <li><code>true</code>: ノードプールはデフォルトノードプールです。</li>
             * <li><code>false</code>: ノードプールはデフォルトノードプールではありません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isDefault(Boolean isDefault) {
                this.isDefault = isDefault;
                return this;
            }

            /**
             * <p>ノードプールの名前。</p>
             * 
             * <strong>example:</strong>
             * <p>default-nodepool</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>ノードプールの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>np615c0e0966124216a0412e10afe0****</p>
             */
            public Builder nodepoolId(String nodepoolId) {
                this.nodepoolId = nodepoolId;
                return this;
            }

            /**
             * <p>リージョン ID。</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>リソースグループの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acfmyvw3wjmb****</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>ノードプールのタイプ。有効な値:</p>
             * <ul>
             * <li><code>ess</code>: 標準ノードプール。マネージドおよび弾力的スケーリングの特徴が含まれます。</li>
             * <li><code>edge</code>: エッジノードプール。</li>
             * <li><code>lingjun</code>: Lingjun ノードプール。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ess</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>ノードプールが更新された時間。</p>
             * 
             * <strong>example:</strong>
             * <p>2025-04-15T15:39:45.41+08:00</p>
             */
            public Builder updated(String updated) {
                this.updated = updated;
                return this;
            }

            public NodepoolInfo build() {
                return new NodepoolInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class CpuOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("nested_virtualization")
        private String nestedVirtualization;

        private CpuOptions(Builder builder) {
            this.nestedVirtualization = builder.nestedVirtualization;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CpuOptions create() {
            return builder().build();
        }

        /**
         * @return nestedVirtualization
         */
        public String getNestedVirtualization() {
            return this.nestedVirtualization;
        }

        public static final class Builder {
            private String nestedVirtualization; 

            private Builder() {
            } 

            private Builder(CpuOptions model) {
                this.nestedVirtualization = model.nestedVirtualization;
            } 

            /**
             * <p>入れ子になった仮想化を有効にするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>disabled: 入れ子になった仮想化を無効にします。</li>
             * <li>enabled: 入れ子になった仮想化を有効にします。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder nestedVirtualization(String nestedVirtualization) {
                this.nestedVirtualization = nestedVirtualization;
                return this;
            }

            public CpuOptions build() {
                return new CpuOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class PrivatePoolOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("match_criteria")
        private String matchCriteria;

        private PrivatePoolOptions(Builder builder) {
            this.id = builder.id;
            this.matchCriteria = builder.matchCriteria;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivatePoolOptions create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return matchCriteria
         */
        public String getMatchCriteria() {
            return this.matchCriteria;
        }

        public static final class Builder {
            private String id; 
            private String matchCriteria; 

            private Builder() {
            } 

            private Builder(PrivatePoolOptions model) {
                this.id = model.id;
                this.matchCriteria = model.matchCriteria;
            } 

            /**
             * <p>ノードプールの非公開プールの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>eap-bp67acfmxazb4****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>ノードプールの非公開プールのタイプ。このパラメーターは、インスタンス起動時の非公開プール容量の一致条件を指定します。エラスティシティ保証または容量予約が効果を発揮すると、インスタンスを起動するための非公開プールが生成されます。有効な値:</p>
             * <ul>
             * <li>Open: オープンモード。システムは自動的にオープンの非公開プールの容量に一致させます。条件を満たす非公開プール容量がない場合、システムはパブリックプールリソースを使用してインスタンスを起動します。このモードでは、PrivatePoolOptions.Id パラメーターを指定する必要はありません。</li>
             * <li>Target: 指定モード。システムは指定された非公開プールの容量を使用してインスタンスを起動します。指定された非公開プール容量が利用できない場合、インスタンスの起動は失敗します。このモードでは、非公開プール ID を指定する必要があるため、PrivatePoolOptions.Id パラメーターが必須です。</li>
             * <li>None: 非公開プールなし。システムは非公開プール容量を使用してインスタンスを起動しません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Open</p>
             */
            public Builder matchCriteria(String matchCriteria) {
                this.matchCriteria = matchCriteria;
                return this;
            }

            public PrivatePoolOptions build() {
                return new PrivatePoolOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class ResourcePoolOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("private_pool_ids")
        private java.util.List<String> privatePoolIds;

        @com.aliyun.core.annotation.NameInMap("strategy")
        private String strategy;

        private ResourcePoolOptions(Builder builder) {
            this.privatePoolIds = builder.privatePoolIds;
            this.strategy = builder.strategy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourcePoolOptions create() {
            return builder().build();
        }

        /**
         * @return privatePoolIds
         */
        public java.util.List<String> getPrivatePoolIds() {
            return this.privatePoolIds;
        }

        /**
         * @return strategy
         */
        public String getStrategy() {
            return this.strategy;
        }

        public static final class Builder {
            private java.util.List<String> privatePoolIds; 
            private String strategy; 

            private Builder() {
            } 

            private Builder(ResourcePoolOptions model) {
                this.privatePoolIds = model.privatePoolIds;
                this.strategy = model.strategy;
            } 

            /**
             * <p>非公開プール ID のリスト。</p>
             */
            public Builder privatePoolIds(java.util.List<String> privatePoolIds) {
                this.privatePoolIds = privatePoolIds;
                return this;
            }

            /**
             * <p>インスタンス作成時に使用されるリソースプール戦略。有効な値:</p>
             * <ul>
             * <li>PrivatePoolFirst: 非公開プールが優先されます。</li>
             * <li>PrivatePoolOnly: 非公開プールのみが使用されます。</li>
             * <li>None: リソースプール戦略は使用されません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PrivatePoolFirst</p>
             */
            public Builder strategy(String strategy) {
                this.strategy = strategy;
                return this;
            }

            public ResourcePoolOptions build() {
                return new ResourcePoolOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class SpotPriceLimit extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instance_type")
        private String instanceType;

        @com.aliyun.core.annotation.NameInMap("price_limit")
        private String priceLimit;

        private SpotPriceLimit(Builder builder) {
            this.instanceType = builder.instanceType;
            this.priceLimit = builder.priceLimit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SpotPriceLimit create() {
            return builder().build();
        }

        /**
         * @return instanceType
         */
        public String getInstanceType() {
            return this.instanceType;
        }

        /**
         * @return priceLimit
         */
        public String getPriceLimit() {
            return this.priceLimit;
        }

        public static final class Builder {
            private String instanceType; 
            private String priceLimit; 

            private Builder() {
            } 

            private Builder(SpotPriceLimit model) {
                this.instanceType = model.instanceType;
                this.priceLimit = model.priceLimit;
            } 

            /**
             * <p>スポットインスタンスのインスタンスタイプ。</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.c6.large</p>
             */
            public Builder instanceType(String instanceType) {
                this.instanceType = instanceType;
                return this;
            }

            /**
             * <p>インスタンスあたりの市場価格。</p>
             * <p>&lt;props=&quot;china&quot;&gt;単位: CNY/時間。</p>
             * <p>&lt;props=&quot;intl&quot;&gt;単位: USD/時間。</p>
             * 
             * <strong>example:</strong>
             * <p>0.39</p>
             */
            public Builder priceLimit(String priceLimit) {
                this.priceLimit = priceLimit;
                return this;
            }

            public SpotPriceLimit build() {
                return new SpotPriceLimit(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class ScalingGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("auto_renew")
        private Boolean autoRenew;

        @com.aliyun.core.annotation.NameInMap("auto_renew_period")
        private Long autoRenewPeriod;

        @com.aliyun.core.annotation.NameInMap("cis_enabled")
        @Deprecated
        private Boolean cisEnabled;

        @com.aliyun.core.annotation.NameInMap("compensate_with_on_demand")
        private Boolean compensateWithOnDemand;

        @com.aliyun.core.annotation.NameInMap("cpu_options")
        private CpuOptions cpuOptions;

        @com.aliyun.core.annotation.NameInMap("data_disks")
        private java.util.List<DataDisk> dataDisks;

        @com.aliyun.core.annotation.NameInMap("deploymentset_id")
        private String deploymentsetId;

        @com.aliyun.core.annotation.NameInMap("desired_size")
        private Long desiredSize;

        @com.aliyun.core.annotation.NameInMap("disk_init")
        private java.util.List<DiskInit> diskInit;

        @com.aliyun.core.annotation.NameInMap("enable_high_density_mode")
        private Boolean enableHighDensityMode;

        @com.aliyun.core.annotation.NameInMap("image_id")
        private String imageId;

        @com.aliyun.core.annotation.NameInMap("image_type")
        private String imageType;

        @com.aliyun.core.annotation.NameInMap("instance_charge_type")
        private String instanceChargeType;

        @com.aliyun.core.annotation.NameInMap("instance_metadata_options")
        private InstanceMetadataOptions instanceMetadataOptions;

        @com.aliyun.core.annotation.NameInMap("instance_patterns")
        private java.util.List<InstancePatterns> instancePatterns;

        @com.aliyun.core.annotation.NameInMap("instance_types")
        private java.util.List<String> instanceTypes;

        @com.aliyun.core.annotation.NameInMap("internet_charge_type")
        private String internetChargeType;

        @com.aliyun.core.annotation.NameInMap("internet_max_bandwidth_out")
        private Long internetMaxBandwidthOut;

        @com.aliyun.core.annotation.NameInMap("key_pair")
        private String keyPair;

        @com.aliyun.core.annotation.NameInMap("login_as_non_root")
        private Boolean loginAsNonRoot;

        @com.aliyun.core.annotation.NameInMap("login_password")
        private String loginPassword;

        @com.aliyun.core.annotation.NameInMap("multi_az_policy")
        private String multiAzPolicy;

        @com.aliyun.core.annotation.NameInMap("on_demand_base_capacity")
        private Long onDemandBaseCapacity;

        @com.aliyun.core.annotation.NameInMap("on_demand_percentage_above_base_capacity")
        private Long onDemandPercentageAboveBaseCapacity;

        @com.aliyun.core.annotation.NameInMap("period")
        private Long period;

        @com.aliyun.core.annotation.NameInMap("period_unit")
        private String periodUnit;

        @com.aliyun.core.annotation.NameInMap("platform")
        private String platform;

        @com.aliyun.core.annotation.NameInMap("private_pool_options")
        private PrivatePoolOptions privatePoolOptions;

        @com.aliyun.core.annotation.NameInMap("ram_policy")
        private String ramPolicy;

        @com.aliyun.core.annotation.NameInMap("ram_role_name")
        private String ramRoleName;

        @com.aliyun.core.annotation.NameInMap("rds_instances")
        private java.util.List<String> rdsInstances;

        @com.aliyun.core.annotation.NameInMap("resource_pool_options")
        private ResourcePoolOptions resourcePoolOptions;

        @com.aliyun.core.annotation.NameInMap("scaling_group_id")
        private String scalingGroupId;

        @com.aliyun.core.annotation.NameInMap("scaling_policy")
        private String scalingPolicy;

        @com.aliyun.core.annotation.NameInMap("security_group_id")
        private String securityGroupId;

        @com.aliyun.core.annotation.NameInMap("security_group_ids")
        private java.util.List<String> securityGroupIds;

        @com.aliyun.core.annotation.NameInMap("security_hardening_os")
        private Boolean securityHardeningOs;

        @com.aliyun.core.annotation.NameInMap("soc_enabled")
        private Boolean socEnabled;

        @com.aliyun.core.annotation.NameInMap("spot_instance_pools")
        private Long spotInstancePools;

        @com.aliyun.core.annotation.NameInMap("spot_instance_remedy")
        private Boolean spotInstanceRemedy;

        @com.aliyun.core.annotation.NameInMap("spot_price_limit")
        private java.util.List<SpotPriceLimit> spotPriceLimit;

        @com.aliyun.core.annotation.NameInMap("spot_strategy")
        private String spotStrategy;

        @com.aliyun.core.annotation.NameInMap("system_disk_bursting_enabled")
        private Boolean systemDiskBurstingEnabled;

        @com.aliyun.core.annotation.NameInMap("system_disk_categories")
        private java.util.List<String> systemDiskCategories;

        @com.aliyun.core.annotation.NameInMap("system_disk_category")
        private String systemDiskCategory;

        @com.aliyun.core.annotation.NameInMap("system_disk_encrypt_algorithm")
        private String systemDiskEncryptAlgorithm;

        @com.aliyun.core.annotation.NameInMap("system_disk_encrypted")
        private Boolean systemDiskEncrypted;

        @com.aliyun.core.annotation.NameInMap("system_disk_kms_key_id")
        private String systemDiskKmsKeyId;

        @com.aliyun.core.annotation.NameInMap("system_disk_performance_level")
        private String systemDiskPerformanceLevel;

        @com.aliyun.core.annotation.NameInMap("system_disk_provisioned_iops")
        private Long systemDiskProvisionedIops;

        @com.aliyun.core.annotation.NameInMap("system_disk_size")
        private Long systemDiskSize;

        @com.aliyun.core.annotation.NameInMap("system_disk_snapshot_policy_id")
        private String systemDiskSnapshotPolicyId;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<Tag> tags;

        @com.aliyun.core.annotation.NameInMap("vswitch_ids")
        private java.util.List<String> vswitchIds;

        private ScalingGroup(Builder builder) {
            this.autoRenew = builder.autoRenew;
            this.autoRenewPeriod = builder.autoRenewPeriod;
            this.cisEnabled = builder.cisEnabled;
            this.compensateWithOnDemand = builder.compensateWithOnDemand;
            this.cpuOptions = builder.cpuOptions;
            this.dataDisks = builder.dataDisks;
            this.deploymentsetId = builder.deploymentsetId;
            this.desiredSize = builder.desiredSize;
            this.diskInit = builder.diskInit;
            this.enableHighDensityMode = builder.enableHighDensityMode;
            this.imageId = builder.imageId;
            this.imageType = builder.imageType;
            this.instanceChargeType = builder.instanceChargeType;
            this.instanceMetadataOptions = builder.instanceMetadataOptions;
            this.instancePatterns = builder.instancePatterns;
            this.instanceTypes = builder.instanceTypes;
            this.internetChargeType = builder.internetChargeType;
            this.internetMaxBandwidthOut = builder.internetMaxBandwidthOut;
            this.keyPair = builder.keyPair;
            this.loginAsNonRoot = builder.loginAsNonRoot;
            this.loginPassword = builder.loginPassword;
            this.multiAzPolicy = builder.multiAzPolicy;
            this.onDemandBaseCapacity = builder.onDemandBaseCapacity;
            this.onDemandPercentageAboveBaseCapacity = builder.onDemandPercentageAboveBaseCapacity;
            this.period = builder.period;
            this.periodUnit = builder.periodUnit;
            this.platform = builder.platform;
            this.privatePoolOptions = builder.privatePoolOptions;
            this.ramPolicy = builder.ramPolicy;
            this.ramRoleName = builder.ramRoleName;
            this.rdsInstances = builder.rdsInstances;
            this.resourcePoolOptions = builder.resourcePoolOptions;
            this.scalingGroupId = builder.scalingGroupId;
            this.scalingPolicy = builder.scalingPolicy;
            this.securityGroupId = builder.securityGroupId;
            this.securityGroupIds = builder.securityGroupIds;
            this.securityHardeningOs = builder.securityHardeningOs;
            this.socEnabled = builder.socEnabled;
            this.spotInstancePools = builder.spotInstancePools;
            this.spotInstanceRemedy = builder.spotInstanceRemedy;
            this.spotPriceLimit = builder.spotPriceLimit;
            this.spotStrategy = builder.spotStrategy;
            this.systemDiskBurstingEnabled = builder.systemDiskBurstingEnabled;
            this.systemDiskCategories = builder.systemDiskCategories;
            this.systemDiskCategory = builder.systemDiskCategory;
            this.systemDiskEncryptAlgorithm = builder.systemDiskEncryptAlgorithm;
            this.systemDiskEncrypted = builder.systemDiskEncrypted;
            this.systemDiskKmsKeyId = builder.systemDiskKmsKeyId;
            this.systemDiskPerformanceLevel = builder.systemDiskPerformanceLevel;
            this.systemDiskProvisionedIops = builder.systemDiskProvisionedIops;
            this.systemDiskSize = builder.systemDiskSize;
            this.systemDiskSnapshotPolicyId = builder.systemDiskSnapshotPolicyId;
            this.tags = builder.tags;
            this.vswitchIds = builder.vswitchIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScalingGroup create() {
            return builder().build();
        }

        /**
         * @return autoRenew
         */
        public Boolean getAutoRenew() {
            return this.autoRenew;
        }

        /**
         * @return autoRenewPeriod
         */
        public Long getAutoRenewPeriod() {
            return this.autoRenewPeriod;
        }

        /**
         * @return cisEnabled
         */
        public Boolean getCisEnabled() {
            return this.cisEnabled;
        }

        /**
         * @return compensateWithOnDemand
         */
        public Boolean getCompensateWithOnDemand() {
            return this.compensateWithOnDemand;
        }

        /**
         * @return cpuOptions
         */
        public CpuOptions getCpuOptions() {
            return this.cpuOptions;
        }

        /**
         * @return dataDisks
         */
        public java.util.List<DataDisk> getDataDisks() {
            return this.dataDisks;
        }

        /**
         * @return deploymentsetId
         */
        public String getDeploymentsetId() {
            return this.deploymentsetId;
        }

        /**
         * @return desiredSize
         */
        public Long getDesiredSize() {
            return this.desiredSize;
        }

        /**
         * @return diskInit
         */
        public java.util.List<DiskInit> getDiskInit() {
            return this.diskInit;
        }

        /**
         * @return enableHighDensityMode
         */
        public Boolean getEnableHighDensityMode() {
            return this.enableHighDensityMode;
        }

        /**
         * @return imageId
         */
        public String getImageId() {
            return this.imageId;
        }

        /**
         * @return imageType
         */
        public String getImageType() {
            return this.imageType;
        }

        /**
         * @return instanceChargeType
         */
        public String getInstanceChargeType() {
            return this.instanceChargeType;
        }

        /**
         * @return instanceMetadataOptions
         */
        public InstanceMetadataOptions getInstanceMetadataOptions() {
            return this.instanceMetadataOptions;
        }

        /**
         * @return instancePatterns
         */
        public java.util.List<InstancePatterns> getInstancePatterns() {
            return this.instancePatterns;
        }

        /**
         * @return instanceTypes
         */
        public java.util.List<String> getInstanceTypes() {
            return this.instanceTypes;
        }

        /**
         * @return internetChargeType
         */
        public String getInternetChargeType() {
            return this.internetChargeType;
        }

        /**
         * @return internetMaxBandwidthOut
         */
        public Long getInternetMaxBandwidthOut() {
            return this.internetMaxBandwidthOut;
        }

        /**
         * @return keyPair
         */
        public String getKeyPair() {
            return this.keyPair;
        }

        /**
         * @return loginAsNonRoot
         */
        public Boolean getLoginAsNonRoot() {
            return this.loginAsNonRoot;
        }

        /**
         * @return loginPassword
         */
        public String getLoginPassword() {
            return this.loginPassword;
        }

        /**
         * @return multiAzPolicy
         */
        public String getMultiAzPolicy() {
            return this.multiAzPolicy;
        }

        /**
         * @return onDemandBaseCapacity
         */
        public Long getOnDemandBaseCapacity() {
            return this.onDemandBaseCapacity;
        }

        /**
         * @return onDemandPercentageAboveBaseCapacity
         */
        public Long getOnDemandPercentageAboveBaseCapacity() {
            return this.onDemandPercentageAboveBaseCapacity;
        }

        /**
         * @return period
         */
        public Long getPeriod() {
            return this.period;
        }

        /**
         * @return periodUnit
         */
        public String getPeriodUnit() {
            return this.periodUnit;
        }

        /**
         * @return platform
         */
        public String getPlatform() {
            return this.platform;
        }

        /**
         * @return privatePoolOptions
         */
        public PrivatePoolOptions getPrivatePoolOptions() {
            return this.privatePoolOptions;
        }

        /**
         * @return ramPolicy
         */
        public String getRamPolicy() {
            return this.ramPolicy;
        }

        /**
         * @return ramRoleName
         */
        public String getRamRoleName() {
            return this.ramRoleName;
        }

        /**
         * @return rdsInstances
         */
        public java.util.List<String> getRdsInstances() {
            return this.rdsInstances;
        }

        /**
         * @return resourcePoolOptions
         */
        public ResourcePoolOptions getResourcePoolOptions() {
            return this.resourcePoolOptions;
        }

        /**
         * @return scalingGroupId
         */
        public String getScalingGroupId() {
            return this.scalingGroupId;
        }

        /**
         * @return scalingPolicy
         */
        public String getScalingPolicy() {
            return this.scalingPolicy;
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        /**
         * @return securityGroupIds
         */
        public java.util.List<String> getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        /**
         * @return securityHardeningOs
         */
        public Boolean getSecurityHardeningOs() {
            return this.securityHardeningOs;
        }

        /**
         * @return socEnabled
         */
        public Boolean getSocEnabled() {
            return this.socEnabled;
        }

        /**
         * @return spotInstancePools
         */
        public Long getSpotInstancePools() {
            return this.spotInstancePools;
        }

        /**
         * @return spotInstanceRemedy
         */
        public Boolean getSpotInstanceRemedy() {
            return this.spotInstanceRemedy;
        }

        /**
         * @return spotPriceLimit
         */
        public java.util.List<SpotPriceLimit> getSpotPriceLimit() {
            return this.spotPriceLimit;
        }

        /**
         * @return spotStrategy
         */
        public String getSpotStrategy() {
            return this.spotStrategy;
        }

        /**
         * @return systemDiskBurstingEnabled
         */
        public Boolean getSystemDiskBurstingEnabled() {
            return this.systemDiskBurstingEnabled;
        }

        /**
         * @return systemDiskCategories
         */
        public java.util.List<String> getSystemDiskCategories() {
            return this.systemDiskCategories;
        }

        /**
         * @return systemDiskCategory
         */
        public String getSystemDiskCategory() {
            return this.systemDiskCategory;
        }

        /**
         * @return systemDiskEncryptAlgorithm
         */
        public String getSystemDiskEncryptAlgorithm() {
            return this.systemDiskEncryptAlgorithm;
        }

        /**
         * @return systemDiskEncrypted
         */
        public Boolean getSystemDiskEncrypted() {
            return this.systemDiskEncrypted;
        }

        /**
         * @return systemDiskKmsKeyId
         */
        public String getSystemDiskKmsKeyId() {
            return this.systemDiskKmsKeyId;
        }

        /**
         * @return systemDiskPerformanceLevel
         */
        public String getSystemDiskPerformanceLevel() {
            return this.systemDiskPerformanceLevel;
        }

        /**
         * @return systemDiskProvisionedIops
         */
        public Long getSystemDiskProvisionedIops() {
            return this.systemDiskProvisionedIops;
        }

        /**
         * @return systemDiskSize
         */
        public Long getSystemDiskSize() {
            return this.systemDiskSize;
        }

        /**
         * @return systemDiskSnapshotPolicyId
         */
        public String getSystemDiskSnapshotPolicyId() {
            return this.systemDiskSnapshotPolicyId;
        }

        /**
         * @return tags
         */
        public java.util.List<Tag> getTags() {
            return this.tags;
        }

        /**
         * @return vswitchIds
         */
        public java.util.List<String> getVswitchIds() {
            return this.vswitchIds;
        }

        public static final class Builder {
            private Boolean autoRenew; 
            private Long autoRenewPeriod; 
            private Boolean cisEnabled; 
            private Boolean compensateWithOnDemand; 
            private CpuOptions cpuOptions; 
            private java.util.List<DataDisk> dataDisks; 
            private String deploymentsetId; 
            private Long desiredSize; 
            private java.util.List<DiskInit> diskInit; 
            private Boolean enableHighDensityMode; 
            private String imageId; 
            private String imageType; 
            private String instanceChargeType; 
            private InstanceMetadataOptions instanceMetadataOptions; 
            private java.util.List<InstancePatterns> instancePatterns; 
            private java.util.List<String> instanceTypes; 
            private String internetChargeType; 
            private Long internetMaxBandwidthOut; 
            private String keyPair; 
            private Boolean loginAsNonRoot; 
            private String loginPassword; 
            private String multiAzPolicy; 
            private Long onDemandBaseCapacity; 
            private Long onDemandPercentageAboveBaseCapacity; 
            private Long period; 
            private String periodUnit; 
            private String platform; 
            private PrivatePoolOptions privatePoolOptions; 
            private String ramPolicy; 
            private String ramRoleName; 
            private java.util.List<String> rdsInstances; 
            private ResourcePoolOptions resourcePoolOptions; 
            private String scalingGroupId; 
            private String scalingPolicy; 
            private String securityGroupId; 
            private java.util.List<String> securityGroupIds; 
            private Boolean securityHardeningOs; 
            private Boolean socEnabled; 
            private Long spotInstancePools; 
            private Boolean spotInstanceRemedy; 
            private java.util.List<SpotPriceLimit> spotPriceLimit; 
            private String spotStrategy; 
            private Boolean systemDiskBurstingEnabled; 
            private java.util.List<String> systemDiskCategories; 
            private String systemDiskCategory; 
            private String systemDiskEncryptAlgorithm; 
            private Boolean systemDiskEncrypted; 
            private String systemDiskKmsKeyId; 
            private String systemDiskPerformanceLevel; 
            private Long systemDiskProvisionedIops; 
            private Long systemDiskSize; 
            private String systemDiskSnapshotPolicyId; 
            private java.util.List<Tag> tags; 
            private java.util.List<String> vswitchIds; 

            private Builder() {
            } 

            private Builder(ScalingGroup model) {
                this.autoRenew = model.autoRenew;
                this.autoRenewPeriod = model.autoRenewPeriod;
                this.cisEnabled = model.cisEnabled;
                this.compensateWithOnDemand = model.compensateWithOnDemand;
                this.cpuOptions = model.cpuOptions;
                this.dataDisks = model.dataDisks;
                this.deploymentsetId = model.deploymentsetId;
                this.desiredSize = model.desiredSize;
                this.diskInit = model.diskInit;
                this.enableHighDensityMode = model.enableHighDensityMode;
                this.imageId = model.imageId;
                this.imageType = model.imageType;
                this.instanceChargeType = model.instanceChargeType;
                this.instanceMetadataOptions = model.instanceMetadataOptions;
                this.instancePatterns = model.instancePatterns;
                this.instanceTypes = model.instanceTypes;
                this.internetChargeType = model.internetChargeType;
                this.internetMaxBandwidthOut = model.internetMaxBandwidthOut;
                this.keyPair = model.keyPair;
                this.loginAsNonRoot = model.loginAsNonRoot;
                this.loginPassword = model.loginPassword;
                this.multiAzPolicy = model.multiAzPolicy;
                this.onDemandBaseCapacity = model.onDemandBaseCapacity;
                this.onDemandPercentageAboveBaseCapacity = model.onDemandPercentageAboveBaseCapacity;
                this.period = model.period;
                this.periodUnit = model.periodUnit;
                this.platform = model.platform;
                this.privatePoolOptions = model.privatePoolOptions;
                this.ramPolicy = model.ramPolicy;
                this.ramRoleName = model.ramRoleName;
                this.rdsInstances = model.rdsInstances;
                this.resourcePoolOptions = model.resourcePoolOptions;
                this.scalingGroupId = model.scalingGroupId;
                this.scalingPolicy = model.scalingPolicy;
                this.securityGroupId = model.securityGroupId;
                this.securityGroupIds = model.securityGroupIds;
                this.securityHardeningOs = model.securityHardeningOs;
                this.socEnabled = model.socEnabled;
                this.spotInstancePools = model.spotInstancePools;
                this.spotInstanceRemedy = model.spotInstanceRemedy;
                this.spotPriceLimit = model.spotPriceLimit;
                this.spotStrategy = model.spotStrategy;
                this.systemDiskBurstingEnabled = model.systemDiskBurstingEnabled;
                this.systemDiskCategories = model.systemDiskCategories;
                this.systemDiskCategory = model.systemDiskCategory;
                this.systemDiskEncryptAlgorithm = model.systemDiskEncryptAlgorithm;
                this.systemDiskEncrypted = model.systemDiskEncrypted;
                this.systemDiskKmsKeyId = model.systemDiskKmsKeyId;
                this.systemDiskPerformanceLevel = model.systemDiskPerformanceLevel;
                this.systemDiskProvisionedIops = model.systemDiskProvisionedIops;
                this.systemDiskSize = model.systemDiskSize;
                this.systemDiskSnapshotPolicyId = model.systemDiskSnapshotPolicyId;
                this.tags = model.tags;
                this.vswitchIds = model.vswitchIds;
            } 

            /**
             * <p>ノードの自動更新を有効にするかどうかを指定します。このパラメーターは、instance_charge_type が PrePaid に設定されている場合にのみ効果を発揮します。有効な値:</p>
             * <ul>
             * <li>true: 自動更新を有効にします。</li>
             * <li>false: 自動更新を無効にします。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder autoRenew(Boolean autoRenew) {
                this.autoRenew = autoRenew;
                return this;
            }

            /**
             * <p>自動更新期間。有効な値:</p>
             * <ul>
             * <li>PeriodUnit が Week に設定されている場合、有効な値は 1、2、3 です。</li>
             * <li>PeriodUnit が Month に設定されている場合、有効な値は 1、2、3、6、12、24、36、48、60 です。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder autoRenewPeriod(Long autoRenewPeriod) {
                this.autoRenewPeriod = autoRenewPeriod;
                return this;
            }

            /**
             * <p><strong>[非推奨]</strong> 代わりに security_hardening_os パラメーターを使用してください。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder cisEnabled(Boolean cisEnabled) {
                this.cisEnabled = cisEnabled;
                return this;
            }

            /**
             * <p>multi_az_policy が COST_OPTIMIZED にセットされている場合に、価格または在庫の制約により十分なスポットインスタンスを作成できない場合、必須の ECS インスタンス数を満たすために従量課金インスタンスを自動的に作成するかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>true: 必須の ECS インスタンス数を満たすために、システムが従量課金インスタンスを自動的に作成することを許可します。</li>
             * <li>false: 必須の ECS インスタンス数を満たすために、システムが従量課金インスタンスを自動的に作成することを許可しません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder compensateWithOnDemand(Boolean compensateWithOnDemand) {
                this.compensateWithOnDemand = compensateWithOnDemand;
                return this;
            }

            /**
             * <p>CPU 関連の構成オプション。</p>
             */
            public Builder cpuOptions(CpuOptions cpuOptions) {
                this.cpuOptions = cpuOptions;
                return this;
            }

            /**
             * <p>ノードのデータディスクのカテゴリやサイズなどの構成の組み合わせ。</p>
             */
            public Builder dataDisks(java.util.List<DataDisk> dataDisks) {
                this.dataDisks = dataDisks;
                return this;
            }

            /**
             * <p>デプロイメントセットの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>ds-bp1d19mmbsv3jf6xxxxx</p>
             */
            public Builder deploymentsetId(String deploymentsetId) {
                this.deploymentsetId = deploymentsetId;
                return this;
            }

            /**
             * <p>ノードプール内の予想ノード数。</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder desiredSize(Long desiredSize) {
                this.desiredSize = desiredSize;
                return this;
            }

            /**
             * <p>ブロックデバイスの初期化構成。</p>
             */
            public Builder diskInit(java.util.List<DiskInit> diskInit) {
                this.diskInit = diskInit;
                return this;
            }

            /**
             * <p>高密度クラウドディスクモードを有効にするかどうかを指定します。このモードは、ノードプールが特定のインスタンスタイプを使用している場合にのみサポートされます。このモードを有効にすると、システムディスクとデータディスクの合計数は、インスタンスタイプでサポートされる高密度クラウドディスクの最大値を超えません。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enableHighDensityMode(Boolean enableHighDensityMode) {
                this.enableHighDensityMode = enableHighDensityMode;
                return this;
            }

            /**
             * <p>カスタムイメージの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>aliyun_3_x64_20G_alibase_20241218.vhd</p>
             */
            public Builder imageId(String imageId) {
                this.imageId = imageId;
                return this;
            }

            /**
             * <p>オペレーティングシステムイメージのタイプ。このフィールドを使用してノードのオペレーティングシステムを指定することを推奨します。有効な値:</p>
             * <ul>
             * <li>AliyunLinux: Alinux2 イメージ</li>
             * <li>AliyunLinuxSecurity: Alinux2 UEFI イメージ</li>
             * <li>AliyunLinux3: Alinux3 イメージ</li>
             * <li>AliyunLinux3Arm64: Alinux3 ARM イメージ</li>
             * <li>AliyunLinux3Security: Alinux3 UEFI イメージ</li>
             * <li>CentOS: CentOS イメージ</li>
             * <li>Windows: Windows イメージ</li>
             * <li>WindowsCore: Windows Core イメージ</li>
             * <li>ContainerOS: コンテナ最適化イメージ</li>
             * <li>AliyunLinux3ContainerOptimized: Alinux3 コンテナ最適化イメージ</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AliyunLinux3</p>
             */
            public Builder imageType(String imageType) {
                this.imageType = imageType;
                return this;
            }

            /**
             * <p>ノードプール内のノードの課金方法。有効な値:</p>
             * <ul>
             * <li>PrePaid: サブスクリプション</li>
             * <li>PostPaid: 従量課金</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PostPaid</p>
             */
            public Builder instanceChargeType(String instanceChargeType) {
                this.instanceChargeType = instanceChargeType;
                return this;
            }

            /**
             * <p>Elastic Compute Service (ECS) インスタンスのメタデータアクセス構成。</p>
             */
            public Builder instanceMetadataOptions(InstanceMetadataOptions instanceMetadataOptions) {
                this.instanceMetadataOptions = instanceMetadataOptions;
                return this;
            }

            /**
             * <p>インスタンスプロパティの構成。</p>
             */
            public Builder instancePatterns(java.util.List<InstancePatterns> instancePatterns) {
                this.instancePatterns = instancePatterns;
                return this;
            }

            /**
             * <p>ノードのインスタンスタイプのリスト。</p>
             */
            public Builder instanceTypes(java.util.List<String> instanceTypes) {
                this.instanceTypes = instanceTypes;
                return this;
            }

            /**
             * <p>ノードのパブリック IP アドレスの課金方法。有効な値:</p>
             * <ul>
             * <li>PayByBandwidth: 帯域幅課金。</li>
             * <li>PayByTraffic: データ転送量課金。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PayByBandwidth</p>
             */
            public Builder internetChargeType(String internetChargeType) {
                this.internetChargeType = internetChargeType;
                return this;
            }

            /**
             * <p>パブリック IP アドレスのアウトバウンド帯域幅の最大値。単位: Mbit/s。有効な値: 1 ~ 100。</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder internetMaxBandwidthOut(Long internetMaxBandwidthOut) {
                this.internetMaxBandwidthOut = internetMaxBandwidthOut;
                return this;
            }

            /**
             * <p>キーペアの名前。このパラメーターまたは login_password のいずれかを指定する必要があります。ノードプールがマネージドノードプールである場合、key_pair のみがサポートされます。</p>
             * 
             * <strong>example:</strong>
             * <p>pro-nodepool</p>
             */
            public Builder keyPair(String keyPair) {
                this.keyPair = keyPair;
                return this;
            }

            /**
             * <p>作成された ECS インスタンスに非ルートユーザーとしてログインするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>true: 非ルートユーザー (ecs-user) としてログインします。</li>
             * <li>false: ルートユーザーとしてログインします。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder loginAsNonRoot(Boolean loginAsNonRoot) {
                this.loginAsNonRoot = loginAsNonRoot;
                return this;
            }

            /**
             * <p>SSH ログインパスワード。このパラメーターまたは key_pair のいずれかを指定する必要があります。パスワードは 8 ~ 30 文字の長さで、大文字、小文字、数字、特殊文字のうち少なくとも 3 種類を含む必要があります。セキュリティ上の理由から、クエリ結果ではパスワードを暗号化します。</p>
             * 
             * <strong>example:</strong>
             * <hr>
             */
            public Builder loginPassword(String loginPassword) {
                this.loginPassword = loginPassword;
                return this;
            }

            /**
             * <p>マルチゾーンスケーリンググループ内の ECS インスタンスのスケーリングポリシー。有効な値:</p>
             * <ul>
             * <li><p>PRIORITY: 指定した vSwitch (VSwitchIds.N) に基づいて ECS インスタンスをスケーリングします。最も優先度の高い vSwitch が存在するアクティブなゾーンで ECS インスタンスを作成できない場合、システムは自動的に次に優先度の高い vSwitch を使用して ECS インスタンスを作成します。</p>
             * </li>
             * <li><p>COST_OPTIMIZED: vCPU の単位価格の昇順で ECS インスタンスを作成します。スケーリング設定で複数のインスタンスタイプが指定されており、課金方法にスポットインスタンスが含まれている場合、システムは優先的にスポットインスタンスを作成します。CompensateWithOnDemand パラメーターを使用して、在庫不足によりスポットインスタンスを作成できない場合に、従量課金インスタンスを自動的に作成するかどうかを指定できます。</p>
             * <blockquote>
             * <p>COST_OPTIMIZED は、スケーリング設定で複数のインスタンスタイプが指定されているか、スポットインスタンスが使用されている場合にのみ効果を発揮します。</p>
             * </blockquote>
             * </li>
             * <li><p>BALANCE: システムは、スケーリンググループで指定されたゾーン全体に ECS インスタンスを均等に割り当てるよう構成されます。在庫不足によりインスタンスがゾーン間に不均等に分散されている場合は、RebalanceInstances 操作を呼び出してリソースのバランスを調整できます。詳細については、「<a href="https://help.aliyun.com/document_detail/71516.html">RebalanceInstances</a>」を参照してください。</p>
             * </li>
             * </ul>
             * <p>デフォルト値: PRIORITY。</p>
             * 
             * <strong>example:</strong>
             * <p>BALANCE</p>
             */
            public Builder multiAzPolicy(String multiAzPolicy) {
                this.multiAzPolicy = multiAzPolicy;
                return this;
            }

            /**
             * <p>スケーリンググループで必須の従量課金インスタンスの最小値。有効な値: 0 ~ 1000。従量課金インスタンスの数がこの値未満の場合、システムは優先的に従量課金インスタンスを作成します。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder onDemandBaseCapacity(Long onDemandBaseCapacity) {
                this.onDemandBaseCapacity = onDemandBaseCapacity;
                return this;
            }

            /**
             * <p>スケーリンググループが従量課金インスタンスの最小値 (on_demand_base_capacity) を満たした後の超過インスタンスにおける従量課金インスタンスの割合。有効な値: 0 ~ 100。</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder onDemandPercentageAboveBaseCapacity(Long onDemandPercentageAboveBaseCapacity) {
                this.onDemandPercentageAboveBaseCapacity = onDemandPercentageAboveBaseCapacity;
                return this;
            }

            /**
             * <p>ノードのサブスクリプション期間。このパラメーターは必須であり、instance_charge_type が PrePaid に設定されている場合にのみ効果を発揮します。有効な値:</p>
             * <ul>
             * <li>period_unit が Week に設定されている場合、有効な値は 1、2、3、4 です。</li>
             * <li>period_unit が Month に設定されている場合、有効な値は 1、2、3、4、5、6、7、8、9、12、24、36、48、60 です。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder period(Long period) {
                this.period = period;
                return this;
            }

            /**
             * <p>ノードの課金エポック。instance_charge_type が PrePaid に設定されている場合は、エポックを指定する必要があります。有効な値:</p>
             * <ul>
             * <li>Month: 月。</li>
             * <li>Week: 計算ユニット (CU) としての週。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Month</p>
             */
            public Builder periodUnit(String periodUnit) {
                this.periodUnit = periodUnit;
                return this;
            }

            /**
             * <p>オペレーティングシステムのディストリビューション。有効な値:</p>
             * <ul>
             * <li>CentOS</li>
             * <li>AliyunLinux</li>
             * <li>Windows</li>
             * <li>WindowsCore</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AliyunLinux</p>
             */
            public Builder platform(String platform) {
                this.platform = platform;
                return this;
            }

            /**
             * <p>ノードプールの非公開プール構成。</p>
             */
            public Builder privatePoolOptions(PrivatePoolOptions privatePoolOptions) {
                this.privatePoolOptions = privatePoolOptions;
                return this;
            }

            /**
             * <p><strong>[非推奨]</strong> 代わりに RAM ロール名 (ram_role_name) を使用します。</p>
             * 
             * <strong>example:</strong>
             * <p>KubernetesWorkerRole-021dc54f-929b-437a-8ae0-34c24d3e****</p>
             */
            public Builder ramPolicy(String ramPolicy) {
                this.ramPolicy = ramPolicy;
                return this;
            }

            /**
             * <p>ワーカー RAM ロールの名前。</p>
             * 
             * <strong>example:</strong>
             * <p>KubernetesWorkerRole-4a4fa089-80c1-48a5-b3c6-9349311f****</p>
             */
            public Builder ramRoleName(String ramRoleName) {
                this.ramRoleName = ramRoleName;
                return this;
            }

            /**
             * <p>ApsaraDB RDS インスタンスを指定すると、クラスター内の ECS インスタンスが自動的に ApsaraDB RDS インスタンスのホワイトリストに追加されます。</p>
             */
            public Builder rdsInstances(java.util.List<String> rdsInstances) {
                this.rdsInstances = rdsInstances;
                return this;
            }

            /**
             * <p>インスタンス作成時に使用されるリソースプールおよびリソースプールポリシー。</p>
             */
            public Builder resourcePoolOptions(ResourcePoolOptions resourcePoolOptions) {
                this.resourcePoolOptions = resourcePoolOptions;
                return this;
            }

            /**
             * <p>スケーリンググループの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>asg-2zeieod8giqmov7z****</p>
             */
            public Builder scalingGroupId(String scalingGroupId) {
                this.scalingGroupId = scalingGroupId;
                return this;
            }

            /**
             * <p>スケーリンググループのスケーリングモード。有効な値:</p>
             * <ul>
             * <li>release: 標準モード。スケーリンググループは、リクエストされたリソースに基づいて ECS インスタンスを作成およびリリースすることでインスタンスをスケーリングします。</li>
             * <li>recycle: 高速モード。スケーリンググループは、ECS インスタンスの作成、停止、起動を行うことでインスタンスをスケーリングし、後続のスケーリング操作を高速化します。インスタンスが停止されている場合、コンピューティングリソースに対しては課金されませんが、ローカルディスクを持つインスタンスを除き、ストレージリソースに対しては引き続き課金されます。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>release</p>
             */
            public Builder scalingPolicy(String scalingPolicy) {
                this.scalingPolicy = scalingPolicy;
                return this;
            }

            /**
             * <p>ノードプールのセキュリティグループ ID。ノードプールが複数のセキュリティグループに関連付けられている場合、この値は security_group_ids の最初の ID です。</p>
             * 
             * <strong>example:</strong>
             * <p>sg-2ze60ockeekspl3d****</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>ノードプールのセキュリティグループ ID のリスト。</p>
             */
            public Builder securityGroupIds(java.util.List<String> securityGroupIds) {
                this.securityGroupIds = securityGroupIds;
                return this;
            }

            /**
             * <p>Alibaba Cloud OS セキュリティ強化を有効にするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>true: Alibaba Cloud OS セキュリティ強化を有効にします。</li>
             * <li>false: Alibaba Cloud OS セキュリティ強化を無効にします。
             * デフォルト値: false。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder securityHardeningOs(Boolean securityHardeningOs) {
                this.securityHardeningOs = securityHardeningOs;
                return this;
            }

            /**
             * <p>MLPS 2.0 セキュリティ強化を有効にするかどうかを指定します。この特徴は、システムイメージが Alibaba Cloud Linux 2 または Alibaba Cloud Linux 3 の場合にのみノードに対して有効にできます。Alibaba Cloud は、MLPS 2.0 Level 3 エディションの Alibaba Cloud Linux 2 および Alibaba Cloud Linux 3 イメージに対して、等級保護コンプライアンスベースラインチェック標準およびスキャンプログラムを提供しています。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder socEnabled(Boolean socEnabled) {
                this.socEnabled = socEnabled;
                return this;
            }

            /**
             * <p>使用可能なインスタンスタイプの数。スケーリンググループは、最も費用対効果の高いインスタンスタイプに基づいてスポットインスタンスを均等に作成します。有効な値: 1 ~ 10。</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder spotInstancePools(Long spotInstancePools) {
                this.spotInstancePools = spotInstancePools;
                return this;
            }

            /**
             * <p>スポットインスタンスの補充を有効にするかどうかを指定します。この特徴を有効にすると、スポットインスタンスが回収されるというシステムメッセージをスケーリンググループが受信した際に、回収されるスポットインスタンスを置き換える新しいインスタンスの作成を試みます。有効な値:</p>
             * <ul>
             * <li>true: スポットインスタンスの補充を有効にします。</li>
             * <li>false: スポットインスタンスの補充を無効にします。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder spotInstanceRemedy(Boolean spotInstanceRemedy) {
                this.spotInstanceRemedy = spotInstanceRemedy;
                return this;
            }

            /**
             * <p>スポットインスタンスの市場価格範囲の構成。</p>
             */
            public Builder spotPriceLimit(java.util.List<SpotPriceLimit> spotPriceLimit) {
                this.spotPriceLimit = spotPriceLimit;
                return this;
            }

            /**
             * <p>スポットインスタンスの入札戦略。有効な値:</p>
             * <ul>
             * <li>NoSpot: 非スポットインスタンス</li>
             * <li>SpotWithPriceLimit: スポットインスタンスの最大値価格を設定します</li>
             * <li>SpotAsPriceGo: 実際の市場価格に従うシステムの自動入札戦略を使用します</li>
             * </ul>
             * <p>詳細については、「<a href="https://help.aliyun.com/document_detail/157759.html">スポットインスタンス</a>」を参照してください。</p>
             * 
             * <strong>example:</strong>
             * <p>NoSpot</p>
             */
            public Builder spotStrategy(String spotStrategy) {
                this.spotStrategy = spotStrategy;
                return this;
            }

            /**
             * <p>システムディスクのバースト機能を有効にするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>true: バースト機能を有効にします。この特徴を有効にすると、ワークロードでデータの読み取りおよび書き込みリクエストが急増した場合、クラウドディスクはワークロードが安定するまで、実際のワークロード条件に基づいて一時的にパフォーマンスを向上させます。</li>
             * <li>false: バースト機能を無効にします。
             * このパラメーターは、system_disk_category が cloud_auto にセットされている場合にのみサポートされます。詳細については、「<a href="https://help.aliyun.com/document_detail/368372.html">ESSD AutoPL ディスク</a>」を参照してください。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder systemDiskBurstingEnabled(Boolean systemDiskBurstingEnabled) {
                this.systemDiskBurstingEnabled = systemDiskBurstingEnabled;
                return this;
            }

            /**
             * <p>システムディスクのカテゴリ。優先度の高いディスクカテゴリが利用できない場合、システムは自動的に優先度リスト内の次のディスクカテゴリを使用してシステムディスクを作成します。</p>
             */
            public Builder systemDiskCategories(java.util.List<String> systemDiskCategories) {
                this.systemDiskCategories = systemDiskCategories;
                return this;
            }

            /**
             * <p>ノードのシステムディスクカテゴリ。有効な値:</p>
             * <ul>
             * <li>cloud_efficiency: Ultra ディスク。</li>
             * <li>cloud_ssd: 標準 SSD。</li>
             * <li>cloud_essd: ESSD。</li>
             * <li>cloud_auto: ESSD AutoPL。</li>
             * <li>cloud_essd_entry: ESSD Entry。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>cloud_efficiency</p>
             */
            public Builder systemDiskCategory(String systemDiskCategory) {
                this.systemDiskCategory = systemDiskCategory;
                return this;
            }

            /**
             * <p>システムディスクに使用される暗号化アルゴリズム。有効な値: aes-256。</p>
             * 
             * <strong>example:</strong>
             * <p>aes-256</p>
             */
            public Builder systemDiskEncryptAlgorithm(String systemDiskEncryptAlgorithm) {
                this.systemDiskEncryptAlgorithm = systemDiskEncryptAlgorithm;
                return this;
            }

            /**
             * <p>システムディスクを暗号化するかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>true: システムディスクを暗号化します。</li>
             * <li>false: システムディスクを暗号化しません。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder systemDiskEncrypted(Boolean systemDiskEncrypted) {
                this.systemDiskEncrypted = systemDiskEncrypted;
                return this;
            }

            /**
             * <p>システムディスクに使用されるキー管理サービス (KMS) キーの ID。</p>
             * 
             * <strong>example:</strong>
             * <p>0e478b7a-4262-4802-b8cb-00d3fb40****</p>
             */
            public Builder systemDiskKmsKeyId(String systemDiskKmsKeyId) {
                this.systemDiskKmsKeyId = systemDiskKmsKeyId;
                return this;
            }

            /**
             * <p>システムディスクのパフォーマンスレベル。このパラメーターは ESSD に対してのみ効果を発揮します。パフォーマンスレベルはディスクサイズに関連しています。詳細については、「<a href="https://help.aliyun.com/document_detail/122389.html">ESSD</a>」を参照してください。有効な値:</p>
             * <ul>
             * <li>PL0: 中間の同時 I/O パフォーマンスと、比較的安定した読み取り/書き込み待機時間。</li>
             * <li>PL1: 中間の同時 I/O パフォーマンスと、比較的安定した読み取り/書き込み待機時間。</li>
             * <li>PL2: 高い同時 I/O パフォーマンスと、安定した読み取り/書き込み待機時間。</li>
             * <li>PL3: 非常に高い同時 I/O パフォーマンスと、非常に安定した読み取り/書き込み待機時間。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder systemDiskPerformanceLevel(String systemDiskPerformanceLevel) {
                this.systemDiskPerformanceLevel = systemDiskPerformanceLevel;
                return this;
            }

            /**
             * <p>システムディスクのプロビジョニング済み読み取りおよび書き込み IOPS。有効な値: 0 ~ min(50,000, 1000 × Capacity - Baseline performance)。Baseline performance = min(1,800 + 50 × Capacity, 50,000)。このパラメーターは、system_disk_category が cloud_auto にセットされている場合にのみサポートされます。詳細については、「<a href="https://help.aliyun.com/document_detail/368372.html">ESSD AutoPL ディスク</a>」を参照してください。</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder systemDiskProvisionedIops(Long systemDiskProvisionedIops) {
                this.systemDiskProvisionedIops = systemDiskProvisionedIops;
                return this;
            }

            /**
             * <p>システムディスクのサイズ。単位: GiB。有効な値: 20 ~ 2048。</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder systemDiskSize(Long systemDiskSize) {
                this.systemDiskSize = systemDiskSize;
                return this;
            }

            /**
             * <p>システムクラウドディスクのスナップショットポリシー。</p>
             * 
             * <strong>example:</strong>
             * <p>sp-bp11g8z59rawcud9****</p>
             */
            public Builder systemDiskSnapshotPolicyId(String systemDiskSnapshotPolicyId) {
                this.systemDiskSnapshotPolicyId = systemDiskSnapshotPolicyId;
                return this;
            }

            /**
             * <p>ECS インスタンスのタグ。</p>
             */
            public Builder tags(java.util.List<Tag> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>vSwitch ID のリスト。</p>
             */
            public Builder vswitchIds(java.util.List<String> vswitchIds) {
                this.vswitchIds = vswitchIds;
                return this;
            }

            public ScalingGroup build() {
                return new ScalingGroup(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class Conditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("last_transition_time")
        private String lastTransitionTime;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Conditions(Builder builder) {
            this.lastTransitionTime = builder.lastTransitionTime;
            this.message = builder.message;
            this.reason = builder.reason;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Conditions create() {
            return builder().build();
        }

        /**
         * @return lastTransitionTime
         */
        public String getLastTransitionTime() {
            return this.lastTransitionTime;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String lastTransitionTime; 
            private String message; 
            private String reason; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(Conditions model) {
                this.lastTransitionTime = model.lastTransitionTime;
                this.message = model.message;
                this.reason = model.reason;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>最後のステータストランジションの時間。ISO 8601 フォーマットで、タイムゾーン情報を含みます。</p>
             * 
             * <strong>example:</strong>
             * <p>20**-**-30T10:39:00+08:00</p>
             */
            public Builder lastTransitionTime(String lastTransitionTime) {
                this.lastTransitionTime = lastTransitionTime;
                return this;
            }

            /**
             * <p>条件の詳細情報。</p>
             * 
             * <strong>example:</strong>
             * <p>AutoUpgradeDisabled</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>条件の理由。</p>
             * 
             * <strong>example:</strong>
             * <p>UpgradeDisabled</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>条件のステータス。</p>
             * 
             * <strong>example:</strong>
             * <p>True</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>条件のタイプ。</p>
             * 
             * <strong>example:</strong>
             * <p>ImageUpgradeReady</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Conditions build() {
                return new Conditions(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class Status extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("conditions")
        private java.util.List<Conditions> conditions;

        @com.aliyun.core.annotation.NameInMap("failed_nodes")
        private Long failedNodes;

        @com.aliyun.core.annotation.NameInMap("healthy_nodes")
        private Long healthyNodes;

        @com.aliyun.core.annotation.NameInMap("initial_nodes")
        private Long initialNodes;

        @com.aliyun.core.annotation.NameInMap("offline_nodes")
        private Long offlineNodes;

        @com.aliyun.core.annotation.NameInMap("removing_nodes")
        private Long removingNodes;

        @com.aliyun.core.annotation.NameInMap("serving_nodes")
        private Long servingNodes;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        @com.aliyun.core.annotation.NameInMap("total_nodes")
        private Long totalNodes;

        private Status(Builder builder) {
            this.conditions = builder.conditions;
            this.failedNodes = builder.failedNodes;
            this.healthyNodes = builder.healthyNodes;
            this.initialNodes = builder.initialNodes;
            this.offlineNodes = builder.offlineNodes;
            this.removingNodes = builder.removingNodes;
            this.servingNodes = builder.servingNodes;
            this.state = builder.state;
            this.totalNodes = builder.totalNodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Status create() {
            return builder().build();
        }

        /**
         * @return conditions
         */
        public java.util.List<Conditions> getConditions() {
            return this.conditions;
        }

        /**
         * @return failedNodes
         */
        public Long getFailedNodes() {
            return this.failedNodes;
        }

        /**
         * @return healthyNodes
         */
        public Long getHealthyNodes() {
            return this.healthyNodes;
        }

        /**
         * @return initialNodes
         */
        public Long getInitialNodes() {
            return this.initialNodes;
        }

        /**
         * @return offlineNodes
         */
        public Long getOfflineNodes() {
            return this.offlineNodes;
        }

        /**
         * @return removingNodes
         */
        public Long getRemovingNodes() {
            return this.removingNodes;
        }

        /**
         * @return servingNodes
         */
        public Long getServingNodes() {
            return this.servingNodes;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return totalNodes
         */
        public Long getTotalNodes() {
            return this.totalNodes;
        }

        public static final class Builder {
            private java.util.List<Conditions> conditions; 
            private Long failedNodes; 
            private Long healthyNodes; 
            private Long initialNodes; 
            private Long offlineNodes; 
            private Long removingNodes; 
            private Long servingNodes; 
            private String state; 
            private Long totalNodes; 

            private Builder() {
            } 

            private Builder(Status model) {
                this.conditions = model.conditions;
                this.failedNodes = model.failedNodes;
                this.healthyNodes = model.healthyNodes;
                this.initialNodes = model.initialNodes;
                this.offlineNodes = model.offlineNodes;
                this.removingNodes = model.removingNodes;
                this.servingNodes = model.servingNodes;
                this.state = model.state;
                this.totalNodes = model.totalNodes;
            } 

            /**
             * <p>ノードプールの現在の条件。ノードプールのさまざまな次元におけるステータス情報を表します。</p>
             */
            public Builder conditions(java.util.List<Conditions> conditions) {
                this.conditions = conditions;
                return this;
            }

            /**
             * <p>失敗したノードの数。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder failedNodes(Long failedNodes) {
                this.failedNodes = failedNodes;
                return this;
            }

            /**
             * <p>正常なノードの数。</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder healthyNodes(Long healthyNodes) {
                this.healthyNodes = healthyNodes;
                return this;
            }

            /**
             * <p>作成中のノードの数。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder initialNodes(Long initialNodes) {
                this.initialNodes = initialNodes;
                return this;
            }

            /**
             * <p>オフラインノードの数。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder offlineNodes(Long offlineNodes) {
                this.offlineNodes = offlineNodes;
                return this;
            }

            /**
             * <p>削除中のノードの数。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder removingNodes(Long removingNodes) {
                this.removingNodes = removingNodes;
                return this;
            }

            /**
             * <p>作業中のノードの数。</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder servingNodes(Long servingNodes) {
                this.servingNodes = servingNodes;
                return this;
            }

            /**
             * <p>ノードプールの状態。有効な値:</p>
             * <ul>
             * <li><code>active</code>: ノードプールはアクティブな状態です。</li>
             * <li><code>scaling</code>: ノードプールはスケーリング中です。</li>
             * <li><code>removing</code>: ノードプールからノードが削除されています。</li>
             * <li><code>deleting</code>: ノードプールは削除中です。</li>
             * <li><code>updating</code>: ノードプールは更新中です。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>ノードプール内のノードの総数。</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder totalNodes(Long totalNodes) {
                this.totalNodes = totalNodes;
                return this;
            }

            public Status build() {
                return new Status(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClusterNodePoolDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClusterNodePoolDetailResponseBody</p>
     */
    public static class TeeConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("tee_enable")
        private Boolean teeEnable;

        private TeeConfig(Builder builder) {
            this.teeEnable = builder.teeEnable;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TeeConfig create() {
            return builder().build();
        }

        /**
         * @return teeEnable
         */
        public Boolean getTeeEnable() {
            return this.teeEnable;
        }

        public static final class Builder {
            private Boolean teeEnable; 

            private Builder() {
            } 

            private Builder(TeeConfig model) {
                this.teeEnable = model.teeEnable;
            } 

            /**
             * <p>機密コンピューティングクラスターを有効にするかどうかを指定します。有効な値:</p>
             * <ul>
             * <li>true: 有効。</li>
             * <li>false: 無効。</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder teeEnable(Boolean teeEnable) {
                this.teeEnable = teeEnable;
                return this;
            }

            public TeeConfig build() {
                return new TeeConfig(this);
            } 

        } 

    }
}
